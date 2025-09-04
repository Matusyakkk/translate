package com.example.translate.di

import com.example.translate.common.Constants
import com.example.translate.data.remote.MyMemoryApi
import com.example.translate.data.repository.MyMemoryRepositoryImpl
import com.example.translate.domain.repository.MyMemoryRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.MY_MEMORY_API_ROOT)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCoinPaprikaApi(retrofit: Retrofit): MyMemoryApi{
        return retrofit.create(MyMemoryApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCoinRepository(api: MyMemoryApi): MyMemoryRepository {
        return MyMemoryRepositoryImpl(api)
    }
}