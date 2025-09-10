package cd.zgeniuscoders.zfoods.modules.authentication.data.network

import cd.zgeniuscoders.zfoods.core.data.network.ValidationErrorDto
import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto(
    var token: String? = null,
    var message: NetworkError? = null,
    var errors: List<ValidationErrorDto>? = null
)
