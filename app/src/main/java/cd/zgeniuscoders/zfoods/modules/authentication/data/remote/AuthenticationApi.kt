package cd.zgeniuscoders.zfoods.modules.authentication.data.remote

import android.util.Log
import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.core.utils.UrlUtils
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.ForgotPasswordDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.LoginDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.RegisterDto
import cd.zgeniuscoders.zfoods.modules.authentication.data.network.ResetPasswordDto
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ForgotPassword
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Register
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.ResetPassword
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException

class AuthenticationApi(val client: HttpClient) {

    suspend fun login(data: Login): NetworkResult<LoginDto, NetworkError> {
        return try {

            val res = client.post(UrlUtils.url("login")) {
                setBody(data)
                contentType(ContentType.Application.Json)
            }

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<LoginDto>())
                422 -> {
                    val error = res.body<LoginDto>()
                    NetworkResult.Error(NetworkError.UNPROCESSING, error)
                }

                in 500..599 -> NetworkResult.Error(NetworkError.INTERNAL_SERVER_ERROR)
                else -> NetworkResult.Error(NetworkError.NO_INTERNET)
            }

        } catch (e: UnresolvedAddressException) {
            return NetworkResult.Error(NetworkError.UNRESOLVED_ADDRESS)
        } catch (e: SerializationException) {
            return NetworkResult.Error(NetworkError.SERIALIZATION_ERROR)
        } catch (e: Exception) {
            return NetworkResult.Error(NetworkError.NO_INTERNET)
        }
    }

    suspend fun register(data: Register): NetworkResult<RegisterDto, NetworkError> {
        return try {
            val res = client.post(UrlUtils.url("register")) {
                setBody(data)
                contentType(ContentType.Application.Json)
            }

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<RegisterDto>())
                422 -> {
                    val error = res.body<RegisterDto>()
                    NetworkResult.Error(NetworkError.UNPROCESSING, error)
                }

                in 500..599 -> NetworkResult.Error(NetworkError.INTERNAL_SERVER_ERROR)
                else -> NetworkResult.Error(NetworkError.NO_INTERNET)
            }

        } catch (e: UnresolvedAddressException) {
            return NetworkResult.Error(NetworkError.UNRESOLVED_ADDRESS)
        } catch (e: SerializationException) {
            return NetworkResult.Error(NetworkError.SERIALIZATION_ERROR)
        } catch (e: Exception) {
            return NetworkResult.Error(NetworkError.NO_INTERNET)
        }
    }

    suspend fun forgotPassword(data: ForgotPassword): ForgotPasswordDto {
        return client.post(UrlUtils.url("forgot-password")) {
            setBody(data)
        }.body<ForgotPasswordDto>()
    }

    suspend fun resetPassword(data: ResetPassword): ResetPasswordDto {
        return client.post(UrlUtils.url("reset-password")) {
            setBody(data)
        }.body<ResetPasswordDto>()
    }

    suspend fun logout(data: Register): Boolean {
        val res = client.post(UrlUtils.url("logout"))
        return res.status.value in 200..299
    }

}