package com.example.amphibians.fake

import com.example.amphibians.data.AmphibianRepository
import com.example.amphibians.data.NetworkAmphibianRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NetworkAmphibianRepositoryTest {

@Test
fun networkAmphibianRepository_getAmphibian_verifyResult(){
    runTest {
        val repository = NetworkAmphibianRepository(
            amphibianApiService = FakeAmphibianApiService()
        )
        assertEquals(
            FakeDataSource.amphibianList ,
            repository.getAmphibian()
        )
    }

}
}