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
        const val PREF_FIRST_VISIT =  ""
        const val PREF_USER = "mall-prefs-user"
        const val PREF_USER_ID = "prefs-user-id"
        const val PREF_USER_NAME = "prefs-user-name"
        const val PREF_USER_Photo = "prefs-user-photo"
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
//
//    fun isDefaultAddressSelected(): Boolean =
//        getDefaultAddress() != null

    fun setToken(token: String)  =
        sharedPreferences
            .edit()
            .putString(PREF_TOKEN, token)
            .apply()
    fun getToken(): String =
        sharedPreferences.getString(PREF_TOKEN, "").toString()
    fun isFirstTime(): Boolean =
        sharedPreferences.getBoolean(PREF_FIRST_VISIT, true)
    fun isFirstTime(isFirstTime: Boolean) {
        sharedPreferences
            .edit()
            .putBoolean(PREF_FIRST_VISIT, isFirstTime)
            .apply()
    }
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

    fun getPrimaryColor() =
        sharedPreferences.getString(
            PREF_PRIMARY_COLOR,
            context.getString(R.string.vendor_primary_color)
        )
    fun setUserID(userId: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_USER_ID, userId)
            .apply()
    }

    fun getUserID() =
        sharedPreferences.getString(
            PREF_USER_ID, ""
        )
    fun setUserName(userName: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_USER_NAME, userName)
            .apply()
    }

    fun getUserName() =
        sharedPreferences.getString(
            PREF_USER_NAME, ""
        )

    fun setUserPhoto(userId: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_USER_Photo, userId)
            .apply()
    }

    fun getUserPhoto() =
        sharedPreferences.getString(
            PREF_USER_Photo, ""
        )

    fun setSecondaryColor(secondaryColor: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_SECONDARY_COLOR, secondaryColor)
            .apply()
    }

    fun getSecondaryColor() =
        sharedPreferences.getString(
            PREF_SECONDARY_COLOR,
            context.getString(R.string.vendor_secondary_color)
        )

    fun setTextColor(textColor: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_TEXT_COLOR, textColor)
            .apply()
    }

    fun getTextColor() =
        sharedPreferences.getString(
            PREF_TEXT_COLOR,
            context.getString(R.string.vendor_secondary_color)
        )


//    fun setAttributes(data: VendorAttributesResponseIndex) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_ATTRIBUTES, gson.toJson(data).toString())
//            .apply()
//    }
//
//    fun getAttributes(): VendorAttributesResponseIndex? {
//        val data = sharedPreferences.getString(PREF_ATTRIBUTES, "")
//        if (data.isNullOrEmpty())
//            return null
//        return gson.fromJson(data, VendorAttributesResponseIndex::class.java)
//    }
//    fun setLogo(logo: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_LOGO, logo)
//            .apply()
//    }
//
//    fun getLogo() =
//        sharedPreferences.getString(PREF_LOGO, "")
//
//    fun setDomain(domain: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_DOMAIN, domain)
//            .apply()
//    }
//
//    fun getDomain() =
//        sharedPreferences.getString(PREF_DOMAIN, "")
//
//    fun setContact(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_CONTACT, contact)
//            .apply()
//    }
//
//    fun getContact() =
//        sharedPreferences.getString(PREF_CONTACT, "")
//
//    fun setCountryCode(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_COUNTRY_CODE, contact)
//            .apply()
//    }
//
//    fun getCountryCode() =
//        sharedPreferences.getString(PREF_COUNTRY_CODE, "")
//
//    fun setHelpCenter(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_HELP_CENTER, contact)
//            .apply()
//    }
//
//    fun getHelpCenter() =
//        sharedPreferences.getString(PREF_HELP_CENTER, "")
//
//    fun setEmailSupport(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_EMAIL_SUPPORT, contact)
//            .apply()
//    }
//
//    fun getEmailSupport() =
//        sharedPreferences.getString(PREF_EMAIL_SUPPORT, "")
//
//    fun setHotLine(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_HOT_LINE, contact)
//            .apply()
//    }
//
//    fun getHotLine() =
//        sharedPreferences.getString(PREF_HOT_LINE, "")
//
//    fun setGooglePlay(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_GOOGLE_PLAY, contact)
//            .apply()
//    }
//
//    fun getGooglePlay() =
//        sharedPreferences.getString(PREF_GOOGLE_PLAY, "")
//
//    fun setAppStore(contact: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_APP_STORE, contact)
//            .apply()
//    }
//
//    fun getAppStore() =
//        sharedPreferences.getString(PREF_APP_STORE, "")
//
    fun setCurrency(currency: String?) {
        sharedPreferences
            .edit()
            .putString(PREF_CURRENCY, currency)
            .apply()
    }
//
//    fun setDisableStore(disableStore: Boolean?) {
//        sharedPreferences
//            .edit()
//            .putBoolean(PREF_DISABLE_STORE, disableStore ?: false)
//            .apply()
//    }
//
//    fun getCurrency() =
//        sharedPreferences.getString(PREF_CURRENCY, "")
//
//    fun setCategoryTheme(theme: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_CATEGORY_THEME, theme)
//            .apply()
//    }
//
//    fun setNavigationTheme(theme: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_NAVIGATION_THEME, theme)
//            .apply()
//    }
//
//    fun getCategoryTheme() =
//        sharedPreferences.getString(PREF_CATEGORY_THEME, "")
//
//    fun getNavigationTheme() =
//        sharedPreferences.getString(PREF_NAVIGATION_THEME, "")
//
//    fun setSubCategoryTheme(theme: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_SUB_CATEGORY_THEME, theme)
//            .apply()
//    }
//
//    fun getSubCategoryTheme() =
//        sharedPreferences.getString(PREF_SUB_CATEGORY_THEME, "")
//
//    fun getDisableStore() =
//        sharedPreferences.getBoolean(PREF_DISABLE_STORE, false)
//
    fun getInActiveColor(): String = "#ced1da"
//
//    fun setSplashLogo(logo: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_SPLASH_LOGO, logo)
//            .apply()
//    }
//
//    fun getSplashLogo() =
//        sharedPreferences.getString(PREF_SPLASH_LOGO, "")
//
//
//    fun setFacebookAppId(id: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_FACEBOOK_PIXEL_APP_ID, id)
//            .apply()
//    }
//
//    fun getFacebookId() =
//        sharedPreferences.getString(PREF_FACEBOOK_PIXEL_APP_ID, "") ?: ""
//
//
//    fun setFacebookClientToken(token: String?) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_FACEBOOK_PIXEL_CLIENT_TOKEN, token)
//            .apply()
//    }
//
//    fun setFacebookClientToken() =
//        sharedPreferences.getString(PREF_FACEBOOK_PIXEL_CLIENT_TOKEN, "") ?: ""
//
//    fun setHasTakeAway(value: Boolean?) {
//        sharedPreferences
//            .edit()
//            .putBoolean(PREF_HAS_TAKE_AWAY, value ?: false)
//            .apply()
//    }

//    fun isHasTakeAway() =
//        sharedPreferences.getBoolean(PREF_HAS_TAKE_AWAY, false)
//    fun setTranslation(translationResponse: GetTranslationResponse) {
//        sharedPreferences
//            .edit()
//            .putString(PREF_TRANSLATION, gson.toJson(translationResponse).toString())
//            .apply()
//    }
//
//    fun getTranslation(): GetTranslationResponse? {
//        val translationResponse = sharedPreferences.getString(PREF_TRANSLATION, "")
//        if (translationResponse.isNullOrEmpty())
//            return null
//        return gson.fromJson(translationResponse, GetTranslationResponse::class.java)
//    }
}