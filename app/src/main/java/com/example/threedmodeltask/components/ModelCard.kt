package com.example.threedmodeltask.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.threedmodeltask.core.ModelCardState
import io.github.sceneview.SceneView
import io.github.sceneview.rememberCameraManipulator
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader

@Composable
fun ModelCard(
    state: ModelCardState,
    onClose: () -> Unit
) {

    var offsetX by remember {
        mutableFloatStateOf(state.offsetX)
    }

    var offsetY by remember {
        mutableFloatStateOf(state.offsetY)
    }

    var cardSize by remember {
        mutableFloatStateOf(300f)
    }

    val engine = rememberEngine()

    val modelLoader = rememberModelLoader(
        engine = engine
    )

    Box(
        modifier = Modifier
            .offset {
                IntOffset(
                    offsetX.toInt(),
                    offsetY.toInt()
                )
            }
            .size(cardSize.dp)
            .border(
                2.dp,
                Color.LightGray
            )
            .background(Color.White)
            .pointerInput(state.interactionMode) {

                if (!state.interactionMode) {

                    detectDragGestures { change, drag ->

                        offsetX += drag.x
                        offsetY += drag.y

                        change.consume()
                    }
                }
            }
    ) {

        SceneView(
            modifier = Modifier.fillMaxSize(),

            engine = engine,

            modelLoader = modelLoader,

            cameraManipulator =
                if (state.interactionMode)
                    rememberCameraManipulator()
                else
                    null

        ) {

            rememberModelInstance(
                modelLoader = modelLoader,
                assetFileLocation =
                    "models/${state.modelFile}"
            )?.let { modelInstance ->

                ModelNode(
                    modelInstance = modelInstance,
                    scaleToUnits = 0.4f,
                    autoAnimate = true
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(1f)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White.copy(alpha = 0.85f)
                    ),
                horizontalArrangement = Arrangement.End
            ) {

                Button(
                    onClick = {
                        state.interactionMode =
                            !state.interactionMode
                    }
                ) {

                    Text(
                        if (state.interactionMode)
                            "Done"
                        else
                            "Interact"
                    )
                }

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Button(
                    onClick = onClose
                ) {
                    Text("X")
                }
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White.copy(alpha = 0.85f)
                    ),
                horizontalArrangement =
                    Arrangement.Center
            ) {

                Button(
                    onClick = {
                        cardSize += 30f
                    }
                ) {
                    Text("+")
                }

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Button(
                    onClick = {
                        cardSize =
                            maxOf(
                                150f,
                                cardSize - 30f
                            )
                    }
                ) {
                    Text("-")
                }
            }
        }
    }
}