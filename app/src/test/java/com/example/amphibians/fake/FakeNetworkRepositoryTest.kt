package com.example.amphibians.fake

import com.example.amphibians.data.AmphibianRepository
import com.example.amphibians.model.Amphibian

class FakeNetworkRepositoryTest: AmphibianRepository {
    override suspend fun getAmphibian(): List<Amphibian>{
        return FakeDataSource.amphibianList
    }

}