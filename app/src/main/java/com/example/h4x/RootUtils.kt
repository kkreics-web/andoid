package com.example.h4x

import java.io.BufferedReader
import java.io.InputStreamReader

object RootUtils {

    fun hasRoot(): Boolean {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "id"))
            val reader = BufferedReader(InputStreamReader(process.inputStream))
            val result = reader.readLine()
            result != null && result.contains("uid=0")
        } catch (e: Exception) {
            false
        }
    }

}