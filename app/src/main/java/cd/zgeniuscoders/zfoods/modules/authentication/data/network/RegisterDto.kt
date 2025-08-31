package cd.zgeniuscoders.zfoods.modules.authentication.data.network

import cd.zgeniuscoders.zfoods.core.utils.Error


data class RegisterDto(
    var token: String? = null,
    var error: Error? = null
)
