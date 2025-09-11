package cd.zgeniuscoders.zfoods.modules.catolog.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Company(
    val id: Int,
    val ownerId: Int,
    val phoneNumber: Int,
    val name: String,
)
