package com.upc.frostlink.features.machines.di

import com.upc.frostlink.features.machines.data.repositoryimpl.EquipmentRepositoryImpl
import com.upc.frostlink.features.machines.domain.repository.EquipmentRepository
import com.upc.frostlink.features.machines.domain.usecase.AddEquipmentUseCase
import com.upc.frostlink.features.machines.domain.usecase.GetEquipmentListUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EquipmentModule {
    
    @Binds
    @Singleton
    abstract fun bindEquipmentRepository(
        equipmentRepositoryImpl: EquipmentRepositoryImpl
    ): EquipmentRepository
    
    companion object {
        @Provides
        @Singleton
        fun provideGetEquipmentListUseCase(
            equipmentRepository: EquipmentRepository
        ): GetEquipmentListUseCase = GetEquipmentListUseCase(equipmentRepository)
        
        @Provides
        @Singleton
        fun provideAddEquipmentUseCase(
            equipmentRepository: EquipmentRepository
        ): AddEquipmentUseCase = AddEquipmentUseCase(equipmentRepository)
    }
}
