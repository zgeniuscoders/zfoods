package cd.zgeniuscoders.zfoods

import android.app.Application
import cd.zgeniuscoders.zfoods.core.di.shareModule
import cd.zgeniuscoders.zfoods.di.appModule
import cd.zgeniuscoders.zfoods.modules.authentication.di.authModule
import cd.zgeniuscoders.zfoods.modules.catolog.di.catalogModule
import cd.zgeniuscoders.zfoods.modules.onboarding.di.onBoardingModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ZFoodApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(applicationContext)
            modules(
                appModule,
                shareModule,
                authModule,
                onBoardingModule,
                catalogModule
            )
        }

    }

}