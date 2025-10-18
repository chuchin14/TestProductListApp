package com.example.productlistapp.features.productList.di

import com.example.productlistapp.features.productList.api.Services
import com.example.productlistapp.features.productList.data.remote.ProductListRemoteDataSource
import com.example.productlistapp.features.productList.domain.GetProductListUseCase
import com.example.productlistapp.features.productList.domain.ProductListRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java
import retrofit2.Retrofit

@InstallIn(SingletonComponent::class)
@Module
object ProductListModule {

    @Singleton
    @Provides
    fun provideProductListRemoteDataSource(retrofit: Retrofit): ProductListRemoteDataSource =
            ProductListRemoteDataSource(apiServices = retrofit.create(Services::class.java))

    @Singleton
    @Provides
    fun provideProductListRepository(productListRemoteDataSource: ProductListRemoteDataSource): ProductListRepository =
            ProductListRepository(productListRemoteDataSource)

    @Singleton
    @Provides
    fun providesGetProductListUseCase(productListRepository: ProductListRepository): GetProductListUseCase =
            GetProductListUseCase(productListRepository)
}