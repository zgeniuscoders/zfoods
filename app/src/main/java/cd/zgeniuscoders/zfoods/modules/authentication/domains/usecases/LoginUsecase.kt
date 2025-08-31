package cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases

import cd.zgeniuscoders.zfoods.core.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.repository.AuthenticationRepository
import kotlinx.coroutines.flow.Flow

class LoginUsecase(
    val service: AuthenticationRepository
) {

    suspend operator fun invoke(data: Login): Flow<NetworkResult<String, NetworkError>> {
        return service.login(data)
    }

}