package cd.zgeniuscoders.zfoods.modules.authentication.data.mappers
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto

fun LoginDto.getToken(): String {
    return token ?: ""
}
