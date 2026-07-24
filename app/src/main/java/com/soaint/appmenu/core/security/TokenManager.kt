package com.soaint.appmenu.core.security

import android.content.SharedPreferences
import android.util.Log
import javax.inject.Inject
import androidx.core.content.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Singleton

import com.auth0.android.jwt.JWT

@Singleton
class TokenManager @Inject constructor(
    private val prefs: SharedPreferences
) {

    init {
        Log.d("TOKEN", "TokenManager: ${this.hashCode()}")
        Log.d("TOKEN", "Prefs: ${prefs.hashCode()}")
    }

    companion object {
        private const val ACCESS_TOKEN = "access_token"
    }

    fun saveTokens(
        accessToken: String
    ) {

        val ok = prefs.edit()
            .putString(ACCESS_TOKEN, accessToken)
            .commit()

        Log.d("TOKEN", "Commit = $ok")
        Log.d("TOKEN", prefs.getString(ACCESS_TOKEN, null).toString())
    }

    fun getAccessToken(): Flow<String> {
        val valueToken = prefs.getString(ACCESS_TOKEN, null) ?: ""
        return flow{ emit(valueToken)}
    }

    fun clear() {
        prefs.edit { clear() }
    }

    fun getRole(): String {

        val token = prefs.getString(ACCESS_TOKEN, null)

        Log.d("TOKEN", "Leyendo token = $token")

        val jwt = JWT(token ?: "")

        Log.d("TOKEN", "Claims = ${jwt.claims.keys}")

        val rol = jwt.getClaim("Rol").asString() ?: ""

        Log.d("TOKEN", "ROL = $rol")

        return rol

    }

}