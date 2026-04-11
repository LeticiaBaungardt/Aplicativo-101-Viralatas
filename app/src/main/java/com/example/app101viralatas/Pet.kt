package com.example.app101viralatas

import java.io.Serializable

data class Pet(
    val name: String,
    val image: Int,
    val type: String,
    val size: String
) : Serializable