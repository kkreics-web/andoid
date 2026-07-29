package com.example.h4x

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File

class ExplorerActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tipo = intent.getStringExtra("tipo") ?: ""

        setContent {
            MaterialTheme {
                ExplorerScreen(this, tipo)
            }
        }
    }
}

@Composable
fun ExplorerScreen(activity: Activity, tipo: String) {

    var currentPath by remember {
        mutableStateOf("/storage/emulated/0")
    }

    var files by remember {
        mutableStateOf(FileManager.listFiles(currentPath))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(10.dp)
    ) {

        Text(
            text = currentPath,
            color = Color.White,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row {

            Button(
                onClick = {

                    val parent = File(currentPath).parent

                    if (parent != null) {
                        currentPath = parent
                        files = FileManager.listFiles(parent)
                    }

                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text("Voltar")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(
                onClick = {

                    val intent = Intent()

                    intent.putExtra("tipo", tipo)
                    intent.putExtra("path", currentPath)

                    activity.setResult(Activity.RESULT_OK, intent)
                    activity.finish()

                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green
                )
            ) {
                Text("Selecionar")
            }

        }

        Spacer(modifier = Modifier.height(15.dp))

        LazyColumn {

            items(files) { file ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            if (file.isDirectory) {

                                currentPath = file.path
                                files = FileManager.listFiles(currentPath)

                            }

                        }
                        .padding(12.dp)
                ) {

                    Text(
                        text =
                            if (file.isDirectory)
                                "📁 ${file.name}"
                            else
                                "📄 ${file.name}",
                        color = Color.White
                    )

                }

                Divider(color = Color.DarkGray)

            }

        }

    }

}