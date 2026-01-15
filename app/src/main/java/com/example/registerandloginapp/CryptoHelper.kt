package com.example.registerandloginapp

import android.util.Base64

object CryptoHelper {
    fun encrypt(password: String): String = Base64.encodeToString(password.toByteArray(), Base64.DEFAULT)
    fun decrypt(encrypted: String): String = String(Base64.decode(encrypted, Base64.DEFAULT))
}