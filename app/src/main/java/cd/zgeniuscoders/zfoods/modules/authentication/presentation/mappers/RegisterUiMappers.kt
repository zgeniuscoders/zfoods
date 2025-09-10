package cd.zgeniuscoders.zfoods.modules.authentication.presentation.mappers

import cd.zgeniuscoders.zfoods.core.presentation.models.FieldErrorUi
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto

fun RegisterDto.toRegisterUiErrors(): List<FieldErrorUi> {
    return errors?.map {
        FieldErrorUi(
            field = it.field,
            message = it.message
        )
    } ?: emptyList()
}
