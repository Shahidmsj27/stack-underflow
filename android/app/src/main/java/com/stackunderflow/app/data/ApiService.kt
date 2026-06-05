package com.stackunderflow.app.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import com.stackunderflow.app.ui.news.NewsItem

data class CardDto(
    val id: String,
    val topic: String,
    val title: String,
    val summary: String,
    val detail: String,
    val category: String,
    val emoji: String
) {
    fun toCardContent() = CardContent(id, topic, title, summary, detail, category, emoji)
}

data class ChatInput(val apiKey: String, val topic: String, val context: String, val message: String)
data class ChatOutput(val reply: String)

interface ApiService {
    @GET("api/cards")
    suspend fun getCards(@Query("category") category: String = "all"): List<CardDto>

    @GET("api/cards/generate")
    suspend fun generateCard(@Query("category") category: String, @Query("apiKey") apiKey: String): CardDto

    @GET("api/news")
    suspend fun getNews(): List<NewsItem>

    @POST("api/bookmarks/toggle")
    suspend fun toggleBookmark(@Query("cardId") cardId: String, @Query("deviceUuid") deviceUuid: String): Map<String, Any>

    @GET("api/bookmarks")
    suspend fun getBookmarkedIds(@Query("deviceUuid") deviceUuid: String): List<String>

    @POST("api/chat")
    suspend fun chat(@Body input: ChatInput): ChatOutput
}

object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val service: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
