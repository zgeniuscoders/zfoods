package cd.zgeniuscoders.zfoods.modules.authentication.domains.models

import kotlinx.serialization.Serializable

@Serializable
data class Register(
    var fullName: String,
    var email: String,
    var password: String
)
