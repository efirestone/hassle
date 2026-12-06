package com.codellyrandom.hassle.core.boot.authentication

import kotlinx.serialization.Serializable

@Serializable
internal data class InitialResponse(
    val type: String,
)
