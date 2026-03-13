package nl.codingwithlinda.smartstep.core.domain.util

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

/* FEEDBACK: This is a global event bus. Any class can call sendMsg(...) and any other class can
 * collect from msgChannel. As the app grows, this becomes very hard to debug because you cannot
 * trace who sends or who listens.
 *
 * There is also a practical risk: trySend() on a Channel will silently drop the message if nobody
 * is collecting at that moment. So messages can be lost without any error.
 *
 * Recommend removing this and instead passing events through the normal dependency chain. If a
 * ViewModel needs to show a snackbar, it can expose its own Channel directly:
 *
 *   class SomeViewModel : ViewModel() {
 *       private val _messages = Channel<String>()
 *       val messages = _messages.receiveAsFlow()
 *   } */
object MessageFromAnywhere {

    private val _msgChannel = Channel<String>()
    val msgChannel = _msgChannel.receiveAsFlow()

    fun sendMsg(msg: String) {
        _msgChannel.trySend(msg)
    }


}