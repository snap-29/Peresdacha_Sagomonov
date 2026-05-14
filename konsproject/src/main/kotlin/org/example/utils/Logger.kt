package org.example.utils

import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object Logger {
    private const val LOG_FILE = "error.log"
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    fun log(message: String) {
        val timestamp = LocalDateTime.now().format(formatter)
        println("[INFO] $timestamp - $message")
    }

    fun logError(error: String) {
        val timestamp = LocalDateTime.now().format(formatter)
        val logMessage = "[ERROR] $timestamp - $error\n"

        try {
            File(LOG_FILE).appendText(logMessage)
            println("[ERROR] $error")
        } catch (e: Exception) {
            println("[ERROR] Не удалось записать в лог: ${e.message}")
            println("[ERROR] $error")
        }
    }
}