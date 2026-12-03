package com.example.praktikum8.repositori

import com.example.praktikum8.apiservice.ServiceApiSiswa
import com.example.praktikum8.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>

    suspend fun getStatusSiswa(id:Int) : DataSiswa

    suspend fun  editStatusSiswa(id:Int, dataSiswa: DataSiswa): retrofit2.Response<Void>

    suspend fun  hapusStatusSiswa(id:Int):retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {
    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getStatusSiswa(id: Int): DataSiswa = serviceApiSiswa.getStatusSiswa(id)
    override suspend fun editStatusSiswa(id: Int, dataSiswa: DataSiswa):retrofit2.Response<Void> = serviceApiSiswa.editStatusSiswa(id, dataSiswa)
    override suspend fun hapusStatusSiswa(id: Int): retrofit2.Response<Void> = serviceApiSiswa.hapusStatusSiswa(id)
}