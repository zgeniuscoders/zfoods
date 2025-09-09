package cd.zgeniuscoders.zfoods.core.di

import cd.zgeniuscoders.zfoods.core.data.services.DatastoreService
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val shareModule = module {
    single<StorageService> {
        val ctx = androidContext();
        DatastoreService(ctx)
    }
}