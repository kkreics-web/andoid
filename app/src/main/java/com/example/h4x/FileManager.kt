package com.example.h4x

import java.io.File
import java.io.BufferedReader
import java.io.InputStreamReader

object FileManager {

    fun listFiles(path: String): List<FileItem> {

        val result = mutableListOf<FileItem>()

        try {

            val folder = File(path)
            val files = folder.listFiles()

            if (files != null) {

                files.sortedBy { it.name.lowercase() }.forEach {

                    result.add(
                        FileItem(
                            name = it.name,
                            path = it.absolutePath,
                            isDirectory = it.isDirectory
                        )
                    )

                }

            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        return result

    }

    fun listFilesRoot(path: String): List<FileItem> {

        val result = mutableListOf<FileItem>()

        try {

            val process = Runtime.getRuntime().exec(
                arrayOf("su", "-c", "ls -a \"$path\"")
            )

            process.waitFor()

            val reader = BufferedReader(
                InputStreamReader(process.inputStream)
            )

            var line: String?

            while (true) {

                line = reader.readLine() ?: break

                if (line == "." || line == "..") continue

                val fullPath = "$path/$line"

                val dirProcess = Runtime.getRuntime().exec(
                    arrayOf("su", "-c", "[ -d \"$fullPath\" ] && echo dir || echo file")
                )

                dirProcess.waitFor()

                val isDir = BufferedReader(
                    InputStreamReader(dirProcess.inputStream)
                ).readLine() == "dir"

                result.add(
                    FileItem(
                        name = line,
                        path = fullPath,
                        isDirectory = isDir
                    )
                )

            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        return result.sortedBy { it.name.lowercase() }

    }

}