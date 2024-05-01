package com.codesroots.data.models.get_translation

import com.codesroots.data.models.responses.languages.get_translation.BackendMessage
import com.codesroots.data.models.responses.languages.get_translation.Cart
import com.codesroots.data.models.responses.languages.get_translation.Checkout
import com.codesroots.data.models.responses.languages.get_translation.Footer
import com.codesroots.data.models.responses.languages.get_translation.ForgotPassword
import com.codesroots.data.models.responses.languages.get_translation.Header
import com.codesroots.data.models.responses.languages.get_translation.Home
import com.codesroots.data.models.responses.languages.get_translation.ProductCell
import com.codesroots.data.models.responses.languages.get_translation.ProductDetails
import com.codesroots.data.models.responses.languages.get_translation.ProductsList
import com.codesroots.data.models.responses.languages.get_translation.Profile
import com.codesroots.data.models.responses.languages.get_translation.ProfileX
import com.codesroots.data.models.responses.languages.get_translation.SideMenu
import com.codesroots.data.models.responses.languages.get_translation.StaticPages

data class GetTranslationResponse(
    val Profile: Profile,
    val SideMenu: SideMenu,
    val cart: Cart,
    val checkout: Checkout,
    val footer: Footer,
    val forgot_password: ForgotPassword,
    val header: Header,
    val home: Home,
    val product_cell: ProductCell,
    val product_details: ProductDetails,
    val products_list: ProductsList,
    val profile: ProfileX,
    val static_pages: StaticPages,
    val backend : BackendMessage

)