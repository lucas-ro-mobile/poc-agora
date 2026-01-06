package br.med.televida.pocagora.config

data class AgoraConfig(
    val appId: String,
    val channelName: String,
    val token: String?,
    val uid: Int
)
