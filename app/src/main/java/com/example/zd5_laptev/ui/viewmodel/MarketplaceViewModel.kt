package com.example.zd5_laptev.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.zd5_laptev.data.Marketplace
import com.example.zd5_laptev.data.MarketplaceRepository

//вьюмодель для работы с репозиторием
class MarketplaceViewModel : ViewModel() {

    val marketplaces: List<Marketplace> = MarketplaceRepository.marketplaces

    //получение площадки по идентификатору
    fun getMarketplaceById(id: Int): Marketplace? {
        return MarketplaceRepository.getMarketplaceById(id)
    }
}
