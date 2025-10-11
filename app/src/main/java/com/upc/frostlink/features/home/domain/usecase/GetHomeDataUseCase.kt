package com.upc.frostlink.features.home.domain.usecase

import com.upc.frostlink.features.home.domain.model.HomeData
import com.upc.frostlink.features.home.domain.repository.HomeRepository
import com.upc.frostlink.shared.utils.Result
import javax.inject.Inject

class GetHomeDataUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke(): Result<HomeData> {
        return homeRepository.getHomeData()
    }
}
