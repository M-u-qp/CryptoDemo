package com.example.testcryptocompose

import androidx.compose.runtime.Composable

@Composable
fun Sha256Screen(state: ScreensState.ShaState) {
    CryptoContent(
        title = "SHA-256 хэш",
        description = "SHA-256 генерирует 256-битное хэш-значение фиксированного размера из входных данных.",
        inputText = state.inputText,
        onInputChange = { state.inputText = it },
        encryptedText = state.hashedText,
        onEncrypt = {
            state.hashedText = CryptoManager.sha256(state.inputText)
        },
        showDecryption = false
    )
}