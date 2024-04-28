package com.codesroots.core.local

import android.content.Context
import android.content.SharedPreferences
import com.codesroots.core.R
import com.google.gson.Gson
import java.util.*
import javax.inject.Inject

public class SharedPrefEncryptionUtil @Inject constructor(
    val sharedPreferences: SharedPreferences,
    val gson: Gson,
    private val context: Context
) {
    companion object {
        const val PREF_TOKEN = "mall-prefs-token"
        const val PREF_USER = "mall-prefs-user"
        const val PREF_USER_ID = "mall-prefs-user-id"
        const val PREF_CART_CODE = "mall-prefs-cart_code"
        const val PREF_LOGGED = "mall-prefs-logged"
        const val PREF_LANGUAGE = "mall-prefs-language"
        const val PREF_NOTIFICATION = "mall-prefs-notification"
        const val PREF_DEFAULT_ADDRESS = "mall-default-address"
        const val PREF_PRIMARY_COLOR = "mall-primary-color"
        const val PREF_SECONDARY_COLOR = "mall-secondary-color"
        const val PREF_TRANSLATION = "mall-translation"
        const val PREF_ATTRIBUTES = "mall-attributes"
        private const val PREF_TEXT_COLOR = "mall-text-color"

        const val PREF_CURRENCY = "mall-currency"

    }


    fun <T> setModelData(model: T, key: String) {
        sharedPreferences
            .edit()
            .putString(key, gson.toJson(model).toString())
            .apply()
    }

    inline fun <reified T> getModelData(key: String, classType: Class<T>): T? {
        val jsonUser = sharedPreferences.getString(key, "")
        if (jsonUser.isNullOrEmpty())
            return null
        return gson.fromJson(jsonUser, classType)
    }

    inline fun <reified T> modelDataIsNotNull(key: String, classType: Class<T>): Boolean =
        getModelData(key, classType) != null

    fun isLogged(isLogged: Boolean) {
        sharedPreferences
            .edit()
            .putBoolean(PREF_LOGGED, isLogged)
            .apply()
    }
    fun isLogged(): Boolean =
        sharedPreferences.getBoolean(PREF_LOGGED, false)


    fun setToken(token: String)  =
        sharedPreferences
            .edit()
            .putString(PREF_TOKEN, token)
            .apply()
    fun getToken(): String =
        sharedPreferences.getString(PREF_TOKEN, "").toString()

    fun updateCartCode(code: String) =
        sharedPreferences
            .edit()
            .putString(PREF_CART_CODE, code)
            .apply()

    fun getCartCode(): String =
        sharedPreferences.getString(PREF_CART_CODE, "").toString()


    fun clearUserPreferenceStorage() {
        sharedPreferences
            .edit()
            .remove(PREF_TOKEN)
            .remove(PREF_USER)
            .remove(PREF_LOGGED)
            .remove(PREF_CART_CODE)
            .apply()
    }

    var lang: String
        get() = sharedPreferences.getString(PREF_LANGUAGE, Locale.getDefault().language).toString()
        set(lang) {
            val edit = sharedPreferences.edit()
            edit.putString(PREF_LANGUAGE, lang)
            edit.apply()
        }

    var isNotificationEnabled: Boolean
        get() = sharedPreferences.getBoolean(PREF_NOTIFICATION, true)
        set(isNotificationEnabled) {
            val edit = sharedPreferences.edit()
            edit.putBoolean(PREF_NOTIFICATION, isNotificationEnabled)
            edit.apply()
        }

    fun setPrimaryColor(primaryColor: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_PRIMARY_COLOR, primaryColor)
            .apply()
    }



    fun setSecondaryColor(secondaryColor: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_SECONDARY_COLOR, secondaryColor)
            .apply()
    }



    fun setTextColor(textColor: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_TEXT_COLOR, textColor)
            .apply()
    }

    fun setCurrency(currency: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_CURRENCY, currency)
            .apply()
    }

}