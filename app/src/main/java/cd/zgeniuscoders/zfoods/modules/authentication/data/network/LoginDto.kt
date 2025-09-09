package cd.zgeniuscoders.zfoods.modules.authentication.data.network

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import kotlinx.serialization.Serializable

@Serializable
data class LoginDto(
    var token: String? = null,
    var message: NetworkError? = null,
    var errors: List<LoginDtoError>? = null
)

@Serializable
data class LoginDtoError(
    val message: String,
    var rule: String,
    var field: String
)