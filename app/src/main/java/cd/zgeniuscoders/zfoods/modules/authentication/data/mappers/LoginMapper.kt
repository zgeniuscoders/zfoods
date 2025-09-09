package cd.zgeniuscoders.zfoods.modules.authentication.data.mappers

import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDtoError

fun LoginDto.getToken(): String {
    return token ?: ""
}

fun LoginDto.getErrors(): List<LoginDtoError>? {
    return errors
}