package org.example.utils

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import org.example.data.Priority
import org.example.data.Task
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object FileManager {
    private val gson: Gson = GsonBuilder()
        .setPrettyPrinting()
        .registerTypeAdapter(LocalDateTime::class.java, LocalDateTimeAdapter())
        .create()

    fun saveTasksToJson(tasks: List<Task>, filename: String): Boolean {
        return try {
            val jsonString = gson.toJson(tasks)
            File(filename).writeText(jsonString)
            Logger.log("Задачи сохранены в файл: $filename")
            true
        } catch (e: Exception) {
            Logger.logError("Ошибка сохранения в файл: ${e.message}")
            false
        }
    }

    fun loadTasksFromJson(filename: String): List<Task>? {
        return try {
            val file = File(filename)
            if (!file.exists()) {
                Logger.log("Файл $filename не найден")
                return null
            }

            val jsonString = file.readText()
            val type = object : TypeToken<List<Task>>() {}.type
            gson.fromJson<List<Task>>(jsonString, type)
        } catch (e: Exception) {
            Logger.logError("Ошибка загрузки из файла: ${e.message}")
            null
        }
    }
}

// Адаптер для LocalDateTime
class LocalDateTimeAdapter : com.google.gson.JsonSerializer<LocalDateTime>,
    com.google.gson.JsonDeserializer<LocalDateTime> {
    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

    override fun serialize(src: LocalDateTime?, typeOfSrc: java.lang.reflect.Type?,
                           context: com.google.gson.JsonSerializationContext?): com.google.gson.JsonElement {
        return com.google.gson.JsonPrimitive(src?.format(formatter))
    }

    override fun deserialize(json: com.google.gson.JsonElement?, typeOfT: java.lang.reflect.Type?,
                             context: com.google.gson.JsonDeserializationContext?): LocalDateTime {
        return LocalDateTime.parse(json?.asString, formatter)
    }
}