package com.nexusmes.app

enum class SpeechModelState { READY, DOWNLOADABLE, DOWNLOADING, UNAVAILABLE, ERROR, UNKNOWN }
data class SpeechAvailability(val advanced:SpeechModelState=SpeechModelState.UNKNOWN,
    val basic:SpeechModelState=SpeechModelState.UNKNOWN,val androidLocal:Boolean=false) {
    fun label():String {
        fun describe(state:SpeechModelState)=when(state) {
            SpeechModelState.READY->"prêt"
            SpeechModelState.DOWNLOADABLE->"à télécharger"
            SpeechModelState.DOWNLOADING->"en téléchargement"
            SpeechModelState.UNAVAILABLE->"incompatible"
            SpeechModelState.ERROR->"vérification en échec"
            SpeechModelState.UNKNOWN->"non vérifié"
        }
        return "Vocal Advanced : ${describe(advanced)} · Basic : ${describe(basic)} · Android local : ${if(androidLocal)"présent" else "absent"}"
    }
}
