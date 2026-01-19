package com.example.amphibians


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.amphibians.screen.AmphibianViewmodel
import com.example.amphibians.screen.HomeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmphibianApp(){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium
                        )
                }
            )
        }

    ) {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background

        ) {

            val amphibianViewmodel: AmphibianViewmodel =
                viewModel(factory = AmphibianViewmodel.Factory)
            HomeScreen(
                amphibianUiState = amphibianViewmodel.amphibianUiState,
                retryAction = amphibianViewmodel ::getAmphibian,
                modifier  = Modifier.fillMaxSize(),
                contentPadding = it
            )

        }

    }

}
@Preview
@Composable
fun AmphibianAppPreview(){
    AmphibianApp()
}