package cd.zgeniuscoders.zfoods.modules.authentication.domains.models

data class ResetPassword(
    var token: String,
    var passwordConfirmation: String,
    var password: String
)
