package com.codesroots.data.models.request.medicine

import com.codesroots.data.GraphqlRequest

class DeleteMedicineReminder(
    val id: String
) {
    fun buildRequestBody(): GraphqlRequest<DeleteMedicineReminder> {
        val query = "{medications(Function: \"Delete\"){id}}"

        return GraphqlRequest(
            query,
            this
        )
    }
}
