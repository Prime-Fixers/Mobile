package com.upc.frostlink.features.home.domain.repository

import com.upc.frostlink.features.home.domain.model.HomeData
import com.upc.frostlink.shared.utils.Result

interface HomeRepository {
    suspend fun getHomeData(): Result<HomeData>
    suspend fun getEquipmentList(): Result<List<com.upc.frostlink.features.home.domain.model.Equipment>>
}
