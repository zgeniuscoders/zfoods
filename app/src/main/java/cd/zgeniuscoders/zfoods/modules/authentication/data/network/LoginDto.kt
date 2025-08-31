package cd.zgeniuscoders.zfoods.modules.authentication.data.network

import cd.zgeniuscoders.zfoods.core.enums.NetworkError

data class LoginDto(
    var token: String? = null,
    var message: NetworkError? = null
)
