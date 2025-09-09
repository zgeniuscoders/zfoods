package cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkErrorWithData
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.repository.AuthenticationRepository
import kotlinx.coroutines.flow.Flow

class LoginUsecase(
    val service: AuthenticationRepository
) {

    suspend operator fun invoke(data: Login): Flow<NetworkResult<String, NetworkErrorWithData<LoginDto>>> {
        return service.login(data)
    }

}