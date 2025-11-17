package com.example.duocita.api

import com.google.gson.Gson
import ua.naiksoftware.stomp.Stomp
import ua.naiksoftware.stomp.StompClient
import ua.naiksoftware.stomp.dto.LifecycleEvent
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.android.schedulers.AndroidSchedulers
import com.example.duocita.model.Message

class ChatService(
    private val wsUrl: String = "ws://10.0.2.2:8080/websocket/websocket" //
) {
    private var stompClient: StompClient? = null
    private val disposables = CompositeDisposable()
    private val gson = Gson()


    fun connect(onMessageReceived: (Message) -> Unit, onError: (String) -> Unit = {}) {

        val client = Stomp.over(Stomp.ConnectionProvider.OKHTTP, wsUrl)
        stompClient = client


        client.withClientHeartbeat(10_000)  // 10s
        client.withServerHeartbeat(10_000)


        disposables.add(
            client.lifecycle()
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ event ->
                    when (event.type) {
                        LifecycleEvent.Type.OPENED -> { /* conectado */ }
                        LifecycleEvent.Type.CLOSED -> { /* cerrado */ }
                        LifecycleEvent.Type.ERROR -> onError("WS error: ${event.exception?.message}")
                        else -> {}
                    }
                }, { e -> onError("Lifecycle error: ${e.message}") })
        )


        client.connect()


        disposables.add(
            client.topic("/topic/messages")
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ frame ->
                    val msg = gson.fromJson(frame.payload, Message::class.java)
                    onMessageReceived(msg)
                }, { e -> onError("Topic error: ${e.message}") })
        )
    }


    fun sendMessage(message: Message, onError: (String) -> Unit = {}) {
        val json = gson.toJson(message)

        val dest = "/app/chat"

        val client = stompClient ?: run {
            onError("STOMP no conectado")
            return
        }

        disposables.add(
            client.send(dest, json)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({}, { e -> onError("Send error: ${e.message}") })
        )
    }

    fun disconnect() {
        try {
            disposables.clear()
            stompClient?.disconnect()
            stompClient = null
        } catch (_: Exception) { }
    }
}
