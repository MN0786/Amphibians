package com.example.amphibians.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.network.HttpException
import com.example.amphibians.AmphibianApplication
import com.example.amphibians.data.AmphibianRepository
import com.example.amphibians.model.Amphibian
import kotlinx.coroutines.launch
import java.io.IOException

class AmphibianViewmodel(
    private val amphibianRepository  : AmphibianRepository
): ViewModel() {

    var amphibianUiState  : AmphibianUiState by mutableStateOf(AmphibianUiState.Loading)
        private set


    init{
        getAmphibian()
    }

    fun getAmphibian(){

        viewModelScope.launch {
            try{
                amphibianUiState = AmphibianUiState.Success(
                    amphibianRepository.getAmphibian()

                )
            }
            catch (e: IOException){
                amphibianUiState = AmphibianUiState.Error
            }
            catch (e : HttpException){
                amphibianUiState = AmphibianUiState.Error
            }


        }
    }










    sealed interface AmphibianUiState{
        data class Success(val amphibians : List<Amphibian>): AmphibianUiState
        object Error: AmphibianUiState
        object Loading : AmphibianUiState

    }


    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as AmphibianApplication)
                val amphibiansRepository = application.container.amphibianRepository
                AmphibianViewmodel(amphibianRepository = amphibiansRepository)
            }
        }
    }
}