package com.example.practicegoogleplaces.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicegoogleplaces.data.model.response.DisplayNameModel
import com.example.practicegoogleplaces.data.model.response.PlaceModel
import com.example.practicegoogleplaces.data.model.response.PlacesSearchTextModel

@Composable
fun PlacesScreen(
    state: PlacesState
){
    Column(
        modifier = Modifier
            .statusBarsPadding()
            .navigationBarsPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            fontStyle = FontStyle.Italic,
            text = "Places Search",
            fontSize = 40.sp,
            modifier = Modifier.padding(top = 16.dp))
        when(state){
            is PlacesState.Loading -> {
                CircularProgressIndicator()
            }
            is PlacesState.Success -> {
                val list = state.data.places.orEmpty()
                LazyColumn() {
                    items(list){item ->
                        Card(
                            elevation = CardDefaults.elevatedCardElevation(8.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .padding(16.dp)
                        ) {
                            Column() {
                                Text(
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 20.sp,
                                    text ="${item.displayName?.text}",
                                    modifier = Modifier
                                        .padding(16.dp)

                                )
                            }

                        }

                    }
                }

            }
            is PlacesState.Error-> {
                Text("Error Fetching Data")
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun PlacesScreenPreview(){
    PlacesScreen(PlacesState.Success(
        PlacesSearchTextModel(
            listOf(
                PlaceModel(displayName = DisplayNameModel("", "Cool Bar"))
            )
        )
    ))
}