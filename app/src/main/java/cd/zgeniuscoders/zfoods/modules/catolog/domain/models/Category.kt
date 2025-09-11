package cd.zgeniuscoders.zfoods.modules.catolog.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: Int,
    val name: String,
    val photo: String
)
