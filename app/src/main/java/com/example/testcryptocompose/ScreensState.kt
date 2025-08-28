package com.example.testcryptocompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.security.KeyPair

object ScreensState {
    class AesState {
        var secretKey by mutableStateOf(CryptoManager.generateAesKey())
        var inputText by mutableStateOf("")
        var encryptedText by mutableStateOf("")
        var decryptedText by mutableStateOf("")
    }

    class RsaState {
        val keyPair: KeyPair = CryptoManager.generateRsaKeyPair()
        var inputText by mutableStateOf("")
        var encryptedText by mutableStateOf("")
        var decryptedText by mutableStateOf("")
    }

    class ShaState {
        var inputText by mutableStateOf("")
        var hashedText by mutableStateOf("")
    }
}