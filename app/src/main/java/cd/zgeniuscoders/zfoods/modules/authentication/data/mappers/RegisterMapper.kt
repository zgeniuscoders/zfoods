package cd.zgeniuscoders.zfoods.modules.authentication.data.mappers

import cd.zgeniuscoders.zfoods.core.data.network.ValidationErrorDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto

fun RegisterDto.getToken(): String {
    return token ?: ""
}

fun RegisterDto.getErrors(): List<ValidationErrorDto>? {
    return errors
}