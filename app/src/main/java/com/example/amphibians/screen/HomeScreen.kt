package com.example.amphibians.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.amphibians.R
import com.example.amphibians.model.Amphibian
import com.example.amphibians.screen.AmphibianViewmodel.AmphibianUiState

@Composable
fun HomeScreen(
    amphibianUiState : AmphibianUiState,
    modifier : Modifier = Modifier ,
    retryAction: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp)
               ){

    when(amphibianUiState){
        is AmphibianUiState.Success -> AmphibianListScreen(
            amphibians = amphibianUiState.amphibians,
            modifier = modifier
                .padding(
                    top = 16.dp,
                    end = 16.dp,
                    start = 16.dp
                ),
            contentPadding = contentPadding
        )
        is AmphibianUiState.Loading -> LoadingScreen(modifier = Modifier.fillMaxSize())

        else->ErrorScreen(
            retryAction ,
            modifier
        )
    }
}
@Composable
fun AmphibianCard(
amphibian: Amphibian ,
modifier : Modifier = Modifier
){
Card(
    shape = RoundedCornerShape(8.dp),
    modifier   = modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.amphibian_title ,amphibian.name , amphibian.type),
            style = MaterialTheme.typography.titleLarge,
            modifier  = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Start ,
            fontWeight = FontWeight.Bold
        )
        AsyncImage(
            modifier  = Modifier.fillMaxWidth(),
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(amphibian.imgSrc)
                .crossfade(true)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            error = painterResource(R.drawable.ic_broken_image),
            placeholder = painterResource(R.drawable.loading_img)

        )
        Text(
            text  = amphibian.description ,
            style = MaterialTheme.typography.titleMedium ,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp)
        )
    }

}


}

@Composable
fun AmphibianListScreen(
    amphibians  : List<Amphibian>,
    modifier : Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)

){

    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        items(
            items = amphibians,
            key = {
                amphibian->
                amphibian.name
            }
        ){
            amphibian->
            AmphibianCard(amphibian = amphibian , modifier.fillMaxSize())
        }
    }

}
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier
    )
}
@Composable
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.loading_failed))
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}



@Preview(showBackground = true)
@Composable
fun AmphibianPreview(){
    val mockData = List(10) {
        Amphibian(
            "Lorem Ipsum - $it",
            "$it",
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do" +
                    " eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad" +
                    " minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip" +
                    " ex ea commodo consequat.",
            imgSrc = ""
        )
    }
    AmphibianListScreen(mockData, Modifier.fillMaxSize())

}