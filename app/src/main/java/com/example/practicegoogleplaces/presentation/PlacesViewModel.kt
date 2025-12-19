package com.example.practicegoogleplaces.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicegoogleplaces.data.model.request.PlacesTextSearchRequestModel
import com.example.practicegoogleplaces.data.model.response.PlacesSearchTextModel
import com.example.practicegoogleplaces.repository.PlacesTxtSearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlacesViewModel @Inject constructor(
    private val repository: PlacesTxtSearchRepository
): ViewModel(){
    // state variable creation
    private val _placesState = MutableStateFlow<PlacesState>(PlacesState.Loading)
    val placesState: StateFlow<PlacesState> = _placesState

    // load data
    init {
        loadPlacesData()
    }

    private fun loadPlacesData() {
        viewModelScope.launch {
            _placesState.value = PlacesState.Loading
            try {
                val request = PlacesTextSearchRequestModel(
                    textQuery = "Seafood restaurants"
                )
                val data = repository.getPlacesBasedOnText(request)
                _placesState.value  = PlacesState.Success(data)
            }catch (e:Exception){
                _placesState.value = PlacesState.Error("${e.message}")
                Log.d("PlacesViewModel", "T${e.message}")
            }
        }
    }


}

// handle states
sealed class PlacesState{
    object Loading: PlacesState()
    data class Success(val data:PlacesSearchTextModel): PlacesState()
    data class Error(val message:String): PlacesState()
}