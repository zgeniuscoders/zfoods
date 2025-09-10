package cd.zgeniuscoders.zfoods.modules.authentication.data.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkErrorWithData
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.authentication.data.mappers.getToken
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.remote.AuthenticationApi
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ForgotPassword
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Register
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ResetPassword
import cd.zgeniuscoders.zfoods.modules.authentication.domains.repository.AuthenticationRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class AuthenticationRepositoryImpl(
    val client: AuthenticationApi
) : AuthenticationRepository {
    override suspend fun login(data: Login): Flow<NetworkResult<String, NetworkErrorWithData<LoginDto>>> =
        callbackFlow {
            val res = client.login(data)
            when (res) {
                is NetworkResult.Error -> trySend(
                    NetworkResult.Error(
                        NetworkErrorWithData(
                            data = res.data,
                            error = res.error
                        )
                    )
                )

                is NetworkResult.Success -> trySend(
                    NetworkResult.Success(res.data.getToken())
                )
            }
            awaitClose()
        }

    override suspend fun register(data: Register): Flow<NetworkResult<String, NetworkErrorWithData<RegisterDto>>> =
        callbackFlow {
            val res = client.register(data)
            when (res) {
                is NetworkResult.Error -> trySend(
                    NetworkResult.Error(
                        NetworkErrorWithData(
                            data = res.data,
                            error = res.error
                        )
                    )
                )

                is NetworkResult.Success -> trySend(
                    NetworkResult.Success(res.data.getToken())
                )
            }
            awaitClose()
        }

    override suspend fun resetPassword(data: ResetPassword): Flow<NetworkResult<Boolean, String>> {
        TODO("Not yet implemented")
    }

    override suspend fun forgotPassword(data: ForgotPassword): Flow<NetworkResult<Boolean, String>> {
        TODO("Not yet implemented")
    }
}