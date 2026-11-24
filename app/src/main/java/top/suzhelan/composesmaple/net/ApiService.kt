package top.suzhelan.composesmaple.net

import retrofit2.http.GET

interface ApiService {

    @GET("user/name")
    suspend fun getUserName(): ApiEnvelope<String>
}