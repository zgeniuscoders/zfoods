package cd.zgeniuscoders.zfoods.modules.authentication.domains.models

import kotlinx.serialization.Serializable

@Serializable
data class Login(
    var email: String,
    var password: String
)
