package com.example.praktikum8.viewmodel

import com.example.praktikum8.modeldata.DataSiswa
sealed interface  StatusUIDetail {
    data class  Success(val statussiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}