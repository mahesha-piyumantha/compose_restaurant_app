package com.example.restaurantcompose.di

import com.example.restaurantcompose.data.repository.AuthRepository
import com.example.restaurantcompose.data.repository.AuthRepositoryImpl
import com.example.restaurantcompose.data.repository.OrderRepository
import com.example.restaurantcompose.data.repository.OrderRepositoryImpl
import com.example.restaurantcompose.data.repository.RestaurantRepository
import com.example.restaurantcompose.data.repository.RestaurantRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindRestaurantRepository(impl: RestaurantRepositoryImpl): RestaurantRepository

    @Binds
    @Singleton
    abstract fun bindOrderRepository(impl: OrderRepositoryImpl): OrderRepository
}