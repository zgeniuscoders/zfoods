package cd.zgeniuscoders.zfoods.core.domain.services

import kotlinx.coroutines.flow.Flow

interface StorageService {

    suspend fun add(data: String, key: String)
    suspend fun add(data: Boolean, key: String)
    suspend fun add(data: Int, key: String)
    suspend fun getString(key: String): Flow<String>
    suspend fun getInt(key: String): Flow<Int>
    suspend fun getBoolean(key: String): Flow<Boolean>
    suspend fun set(key: String, data: String)
    suspend fun set(key: String, data: Boolean)
    suspend fun set(key: String, data: Int)

    suspend fun clear(key: String)
}