package com.example.testcryptocompose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AesScreen(state: ScreensState.AesState) {
    CryptoContent(
        title = "AES шифрование",
        description = "Advanced Encryption Standard (AES) - это симметричный алгоритм шифрования.",
        inputText = state.inputText,
        onInputChange = { state.inputText = it },
        encryptedText = state.encryptedText,
        decryptedText = state.decryptedText,
        onEncrypt = {
            state.encryptedText = CryptoManager.encryptAes(state.inputText, state.secretKey)
        },
        onDecrypt = {
            state.decryptedText = CryptoManager.decryptAes(state.encryptedText, state.secretKey)
        },
        showDecryption = true
    )
}