package cd.zgeniuscoders.zfoods.core.data.network

import kotlinx.serialization.Serializable

@Serializable
data class ValidationErrorDto(
    val message: String,
    var rule: String,
    var field: String
)
