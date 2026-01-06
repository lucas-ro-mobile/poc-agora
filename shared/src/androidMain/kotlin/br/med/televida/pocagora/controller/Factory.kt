package br.med.televida.pocagora.controller

import android.content.Context
import kotlinx.coroutines.CoroutineScope

fun createVideoCallController(
    context: Any,
    coroutineScope: CoroutineScope
): VideoCallController {
    return AndroidVideoCallController(
        context = context as Context,
        coroutineScope = coroutineScope
    )
}