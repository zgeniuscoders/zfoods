package cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkErrorWithData
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Register
import cd.zgeniuscoders.zfoods.modules.authentication.domains.repository.AuthenticationRepository
import kotlinx.coroutines.flow.Flow

class RegisterUsecase(
    val service: AuthenticationRepository
) {

    suspend operator fun invoke(data: Register): Flow<NetworkResult<String, NetworkErrorWithData<RegisterDto>>> {
        return service.register(data)
    }

}