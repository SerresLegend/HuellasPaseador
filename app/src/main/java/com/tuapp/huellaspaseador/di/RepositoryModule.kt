package com.tuapp.huellaspaseador.di

import com.tuapp.huellaspaseador.data.remote.repository.PaseadorRepositoryImpl
import com.tuapp.huellaspaseador.domain.repository.PaseadorRepository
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
    abstract fun bindPaseadorRepository(
        impl: PaseadorRepositoryImpl
    ): PaseadorRepository
}