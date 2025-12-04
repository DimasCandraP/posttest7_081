package com.dimas.posttest7_081

import com.google.gson.annotations.SerializedName

data class Book(
    val title: String?,
    @SerializedName("releaseDate")
    val releaseDate: String?,
    val pages: Int?,
    val cover: String?,
    val description: String?
)
