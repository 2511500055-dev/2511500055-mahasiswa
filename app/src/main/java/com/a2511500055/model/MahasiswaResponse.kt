package com.a2511500055.model

import com.google.gson.annotations.SerializedName

data class Mahasiswa(
    @SerializedName("id")
    val id: String,
    @SerializedName("nim")
    val nim: String,
    @SerializedName("nama")
    val nama: String,
    @SerializedName("jurusan")
    val jurusan: String
)

data class MahasiswaResponse(
    @SerializedName("status")
    val status: Boolean,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("data")
    val data: List<Mahasiswa>? = null
)

data class MahasiswaDetailResponse(
    @SerializedName("status")
    val status: Boolean,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("data")
    val data: Mahasiswa? = null
)

data class MahasiswaPostResponse(
    @SerializedName("status")
    val status: Boolean,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("data")
    val data: PostId? = null
)

data class PostId(
    @SerializedName("id")
    val id: String? = null
)