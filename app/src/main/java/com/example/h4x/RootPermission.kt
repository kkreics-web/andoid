package com.example.h4x

object RootPermission {

    fun requestRoot(): Boolean {

        return try {

            val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "echo ROOT"))

            process.waitFor()

            process.exitValue() == 0

        } catch (e: Exception) {

            false

        }

    }

}