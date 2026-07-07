package com.example.dwolla_fintech_sandboxapi.screens.utils

import android.util.Base64
import org.json.JSONObject

object JwtUtils {

    // Decode payload
    fun decodePayload(token: String): JSONObject? {
        return try {

            val parts = token.split(".")

            if (parts.size != 3) return null

            val payload = parts[1]

            val decodedBytes = Base64.decode(
                payload,
                Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING
            )

            val json = String(decodedBytes, Charsets.UTF_8)

            JSONObject(json)

        } catch (e: Exception) {
            null
        }
    }

    // Get user id
    fun getUserId(token: String): Int? {
        val payload = decodePayload(token) ?: return null
        return payload.optInt("user_id", -1)
    }

    // Check expiry
    fun isExpired(token: String): Boolean {
        val payload = decodePayload(token) ?: return true

        val exp = payload.optLong("exp", 0)
        val currentTime = System.currentTimeMillis() / 1000

        return currentTime > exp
    }
}