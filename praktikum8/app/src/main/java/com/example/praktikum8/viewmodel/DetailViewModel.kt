package com.example.praktikum8.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.praktikum8.modeldata.DataSiswa
import com.example.praktikum8.repositori.RepositoryDataSiswa
import com.example.praktikum8.uicontroller.route.DestinasiDetail
import androidx.compose.runtime.getValue

sealed interface  StatusUIDetail {
    data class  Success(val statussiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa: RepositoryDataSiswa):
    ViewModel(){

    private val idSiswa: Int = checkNotNull(savedStateHandle(DestinasiDetail.itemIdArg))

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getStatusSiswa()
    }
}