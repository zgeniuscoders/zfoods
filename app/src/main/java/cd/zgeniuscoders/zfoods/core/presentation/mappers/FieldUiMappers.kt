package cd.zgeniuscoders.zfoods.core.presentation.mappers

import cd.zgeniuscoders.zfoods.core.presentation.models.FieldErrorUi
fun List<FieldErrorUi>.hasFieldError(field: String): FieldErrorUi? {
    val res = this.firstOrNull { it.field == field }
    return res
}
