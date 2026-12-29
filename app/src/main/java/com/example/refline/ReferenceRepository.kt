package com.example.refline

import android.content.Context
import org.json.JSONArray

class ReferenceRepository(
    private val context: Context
) {

    fun loadItems(): List<ReferenceItem> {

        val language =
            context.resources.configuration
                .locales[0].language

        val suffix = if (language == "en") {
            "en"
        } else {
            "ru"
        }

        val json = context.assets
            .open("reference.json")
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }

        val array = JSONArray(json)

        return (0 until array.length()).map { index ->

            val item = array.getJSONObject(index)

            ReferenceItem(
                id = item.getString("id"),
                title = item.getString("title_$suffix"),
                description = item.getString(
                    "description_$suffix"
                )
            )
        }
    }
}
