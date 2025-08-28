package com.example.testcryptocompose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight

enum class CryptoType(
    val title: String,
    val icon: ImageVector
) {
    AES("AES", Icons.Default.Security),
    RSA("RSA", Icons.Default.VpnKey),
    SHA256("SHA-256", Icons.Default.Lock)
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CryptoScreen(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf(CryptoType.AES) }

    val aesState = remember { ScreensState.AesState() }
    val rsaState = remember { ScreensState.RsaState() }
    val shaState = remember { ScreensState.ShaState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Crypto Demo",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                CryptoType.entries.forEach { type ->
                    NavigationBarItem(
                        icon = { Icon(type.icon, contentDescription = type.title) },
                        label = { Text(type.title) },
                        selected = currentScreen == type,
                        onClick = { currentScreen = type }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentScreen) {
                CryptoType.AES -> AesScreen(state = aesState)
                CryptoType.RSA -> RsaScreen(state = rsaState)
                CryptoType.SHA256 -> Sha256Screen(state = shaState)
            }
        }
    }
}