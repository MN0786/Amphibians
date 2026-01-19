package com.example.amphibians.fake

import com.example.amphibians.rule.TestDispatcherRule
import com.example.amphibians.screen.AmphibianViewmodel
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class AmphibianViewmodelTest {
    @get:Rule
    val  testDispatcher  = TestDispatcherRule()
    @Test
    fun amphibianViewmodel_getAmphibian_verifyAmphibianUiStateSuccess(){
        val amphibianViewmodel = AmphibianViewmodel(
            amphibianRepository = FakeNetworkRepositoryTest()
        )
        assertEquals(
            AmphibianViewmodel.AmphibianUiState.Success(FakeDataSource.amphibianList),
            amphibianViewmodel.amphibianUiState
        )

    }
}