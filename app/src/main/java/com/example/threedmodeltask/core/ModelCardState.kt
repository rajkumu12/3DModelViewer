package com.example.threedmodeltask.core

data class ModelCardState(
    val id: String,
    val modelFile: String,

    var offsetX: Float = 100f,
    var offsetY: Float = 100f,

    var scale: Float = 1f,

    var interactionMode: Boolean = false
)