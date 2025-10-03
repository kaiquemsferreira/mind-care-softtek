package com.softtek.mindcareapp.data.remote

import retrofit2.http.*
import retrofit2.Response

data class MoodBody(
    val anonId: String,
    val mood: String,
    val timestamp: Long,
    val notes: String? = null
)

data class ProgressBody(
    val anonId: String,
    val score: Int,
    val timestamp: Long
)

data class AnswerBody(
    val anonId: String,
    val questionId: String,
    val answer: String,
    val timestamp: Long
)

data class RiskInput(
    val recentMoods: List<Map<String, Any?>> = emptyList(),
    val questionnaire: List<Map<String, Any?>> = emptyList()
)

data class RiskOutput(val risk: String, val total: Int)

interface ApiService {
    @GET("/")
    suspend fun ping(): Map<String, Any?>

    @POST("moods")
    suspend fun postMood(@Body body: MoodBody): Response<Unit>

    @GET("moods")
    suspend fun getMoods(): List<MoodBody>

    @POST("progress")
    suspend fun postProgress(@Body body: ProgressBody): Response<Unit>

    @GET("progress")
    suspend fun getProgress(): List<ProgressBody>

    @POST("psychosocialAnswers")
    suspend fun postAnswer(@Body body: AnswerBody): Response<Unit>

    @POST("psychosocialAnswers/batch")
    suspend fun postAnswers(@Body body: List<AnswerBody>): Response<Unit>

    @POST("risk/score")
    suspend fun risk(@Body body: RiskInput): RiskOutput
}
