package com.example.praktikum8.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.praktikum8.modeldata.DataSiswa
import com.example.praktikum8.repositori.RepositoryDataSiswa
import com.example.praktikum8.uicontroller.route.DestinasiDetail
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okio.IOException
import android.annotation.SuppressLint
import retrofit2.HttpException
import retrofit2.Response


sealed interface  StatusUIDetail {
    data class  Success(val statussiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa: RepositoryDataSiswa):
    ViewModel(){

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getStatusSiswa()
    }

    fun getStatusSiswa(){
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                StatusUIDetail.Success(statussiswa = repositoryDataSiswa.getStatusSiswa(idSiswa))
            }
            catch (e: IOException){
                StatusUIDetail.Error
            }
            catch (e: HttpException){
                StatusUIDetail.Error
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    suspend fun  hapusStatusSiswa() {
        val resp: Response<Void> = repositoryDataSiswa.hapusStatusSiswa(idSiswa)

        if (resp.isSuccessful){
            println("Sukses hapus Data: ${(resp.message())}")
        }else{
            println("Gagal Hapus Data : ${resp.errorBody()}")
        }
    }
}

class EditViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel(){
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa:Int = checkNotNull((savedStateHandle[DestinasiDetail.itemIdArg]))
    init {
        viewModelScope.launch {
            uiStateSiswa = repositoryDataSiswa.getStatusSiswa(idSiswa)
                .toUiStateSiswa(true)
        }
    }
    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))

    }
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState){
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }
}