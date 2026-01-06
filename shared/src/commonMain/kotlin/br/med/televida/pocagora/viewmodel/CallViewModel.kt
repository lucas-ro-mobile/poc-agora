package br.med.televida.pocagora.viewmodel

import br.med.televida.pocagora.domain.CallEvent
import br.med.televida.pocagora.domain.CallState
import br.med.televida.pocagora.usecase.VideoCallUseCase
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * ViewModel multiplataforma.
 *
 * Responsável apenas por:
 * - Expor estados da chamada
 * - Expor eventos pontuais
 * - Delegar ações ao UseCase
 *
 * NÃO conhece:
 * - Android
 * - SDK Agora
 * - Context
 */
class CallViewModel(
    private val useCase: VideoCallUseCase
) {

    val callState: StateFlow<CallState>
        get() = useCase.controller.callState

    val callEvents: SharedFlow<CallEvent>
        get() = useCase.controller.events

    fun joinCall() {
        println("CallViewModel -> joinCall()")
        useCase.joinCall()
    }

    fun leaveCall() {
        println("CallViewModel -> leaveCall()")
        useCase.endCall()
    }

    fun toggleAudio(isMuted: Boolean) {
        useCase.muteAudio(isMuted)
    }

    fun toggleVideo(isMuted: Boolean) {
        useCase.muteVideo(isMuted)
    }

    fun onCleared() {
        println("CallViewModel -> onCleared()")
        useCase.release()
    }
}
