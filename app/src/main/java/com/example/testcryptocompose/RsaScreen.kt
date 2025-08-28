package com.example.testcryptocompose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RsaScreen(state: ScreensState.RsaState) {
    CryptoContent(
        title = "RSA шифрование",
        description = "RSA - это асимметричный криптографический алгоритм, использующий пары открытых и закрытых ключей.",
        inputText = state.inputText,
        onInputChange = { state.inputText = it },
        encryptedText = state.encryptedText,
        decryptedText = state.decryptedText,
        onEncrypt = {
            state.encryptedText = CryptoManager.encryptRsa(state.inputText, state.keyPair.public)
        },
        onDecrypt = {
            state.decryptedText = CryptoManager.decryptRsa(state.encryptedText, state.keyPair.private)
        },
        showDecryption = true
    )
}