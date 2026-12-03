package com.nexusmes.app

import org.json.JSONObject
import java.util.UUID

internal object ReportImportPolicy {
    fun prepare(source:JSONObject):JSONObject {
        val record=JSONObject(source.toString())
        require(listOf("date","chantier","client","elapsed","kind","report","workNote").any(record::has)){"Le fichier contient un élément qui n’est pas un rapport."}
        val id=record.optString("id").ifBlank{UUID.randomUUID().toString()}
        require(id.matches(Regex("[A-Za-z0-9-]{1,64}"))){"Identifiant de rapport invalide"}
        listOf("elapsed","aller","retour","pause","attente").filter(record::has).forEach{key->
            val value=record.opt(key)
            if(value!=null && value!=JSONObject.NULL && value.toString().isNotBlank())
                require(value.toString().toLongOrNull()?.let{it>=0}==true){"Durée invalide dans le rapport importé."}
        }
        record.put("id",id).put("imported",true)
        return record
    }
}
