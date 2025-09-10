package cd.zgeniuscoders.zfoods.modules.authentication.domains.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkErrorWithData
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ForgotPassword
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Register
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ResetPassword
import kotlinx.coroutines.flow.Flow

interface AuthenticationRepository {

    suspend fun login(data: Login): Flow<NetworkResult<String, NetworkErrorWithData<LoginDto>>>

    suspend fun register(data: Register): Flow<NetworkResult<String, NetworkErrorWithData<RegisterDto>>>

    suspend fun resetPassword(data: ResetPassword): Flow<NetworkResult<Boolean, String>>

    suspend fun forgotPassword(data: ForgotPassword): Flow<NetworkResult<Boolean, String>>

}