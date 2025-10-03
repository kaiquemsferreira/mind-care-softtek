package com.softtek.mindcareapp.data.model

data class PsychosocialQuestion(
    val id: Int,
    val text: String,
    var selectedAnswer: Int? = null
)