package com.example.h4x

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

class ConfigActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                ConfigScreen(this)
            }
        }
    }
}

@Composable
fun ConfigScreen(activity: Activity) {
    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) {
            // Não precisa fazer nada aqui por enquanto.
        }
    LaunchedEffect(Unit) {

        PermissionManager.solicitarPermissoes(activity)

        val faltando = PermissionManager
            .permissoesNecessarias()
            .filter {

                ContextCompat.checkSelfPermission(
                    activity,
                    it
                ) != PackageManager.PERMISSION_GRANTED

            }

        if (faltando.isNotEmpty()) {

            permissionLauncher.launch(
                faltando.toTypedArray()
            )

        }

    }
    val origem = remember { mutableStateOf("") }
    val destino = remember { mutableStateOf("") }
    val explorerLauncher =
        rememberLauncherForActivityResult(
            contract = StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                val path = result.data?.getStringExtra("path") ?: return@rememberLauncherForActivityResult
                val tipo = result.data?.getStringExtra("tipo") ?: ""

                if (tipo == "origem") {
                    origem.value = path
                } else if (tipo == "destino") {
                    destino.value = path
                }

            }

        }
    val selecionarOrigem =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocumentTree()
        ) { uri: Uri? ->

            if (uri != null) {

                activity.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or
                            Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )

                origem.value = uri.toString()

            }

        }

    val selecionarDestino =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocumentTree()
        ) { uri: Uri? ->

            if (uri != null) {

                activity.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or
                            Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )

                destino.value = uri.toString()

            }

        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "H4X",
            color = Color.White,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Configuração",
            color = Color.Red,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Origem",
            color = Color.Red,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = origem.value,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Red,
                unfocusedBorderColor = Color.Red,
                focusedContainerColor = Color.Black,
                unfocusedContainerColor = Color.Black,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.Red
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                if (RootUtils.hasRoot()) {

                    explorerLauncher.launch(
                        Intent(
                            activity,
                            ExplorerActivity::class.java
                        ).putExtra("tipo", "origem")
                    )

                } else {

                    selecionarOrigem.launch(null)

                }

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            modifier = Modifier
                .width(120.dp)
                .height(38.dp)
        ) {
            Text("Selecionar", color = Color.Black)
        }

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Destino",
            color = Color.Red,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = destino.value,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Red,
                unfocusedBorderColor = Color.Red,
                focusedContainerColor = Color.Black,
                unfocusedContainerColor = Color.Black,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.Red
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                if (RootUtils.hasRoot()) {

                    explorerLauncher.launch(
                        Intent(
                            activity,
                            ExplorerActivity::class.java
                        ).putExtra("tipo", "destino")
                    )

                } else {

                    selecionarDestino.launch(null)

                }

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            modifier = Modifier
                .width(120.dp)
                .height(38.dp)
        ) {
            Text(
                "Selecionar",
                color = Color.Black
            )
        }


        Spacer(modifier = Modifier.height(30.dp))

        OutlinedButton(
            onClick = {
                // Vamos implementar o salvamento na próxima etapa
            }
        ) {
            Text(
                "Salvar",
                color = Color.Red
            )
        }

        Spacer(modifier = Modifier.weight(1f))


        OutlinedButton(
            onClick = {
                activity.finish()
            }
        ) {
            Text(
                "Fechar",
                color = Color.Red
            )
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}