package com.example.threedmodeltask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.threedmodeltask.components.ModelCard
import com.example.threedmodeltask.core.ModelCardState
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelLoader
import java.util.UUID

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val engine = rememberEngine()

            val modelLoader = rememberModelLoader(
                engine = engine
            )
            val availableModels = listOf(
                "helmet.glb",
                "chair.glb",
                "robot.glb"
            )
            val modelCards = remember {
                mutableStateListOf<ModelCardState>()
            }


            Box(
                modifier = Modifier.fillMaxSize()
            ){
//                SceneView(
//                    modifier = Modifier.fillMaxSize(),
//
//                    engine = engine,
//
//                    modelLoader = modelLoader,
//
//                    cameraManipulator =
//                        rememberCameraManipulator()
//                ) {
//
//
//                    loadedModels.forEachIndexed { index, item ->
//
//                        rememberModelInstance(
//                            modelLoader = modelLoader,
//                            assetFileLocation = "models/${item.file}"
//                        )?.let { modelInstance ->
//
//                            ModelNode(
//                                modelInstance = modelInstance,
//                                scaleToUnits = 0.4f,
//                                autoAnimate = true,
//                                position = io.github.sceneview.math.Position(
//                                    x = index * 0.8f
//                                )
//                            )
//                        }
//                    }
//
//                }
                modelCards.forEach { item ->

                    ModelCard(
                        state = item,
                        onClose = {
                            modelCards.remove(item)
                        }
                    )
                }
                LazyRow(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp).statusBarsPadding().padding(bottom = 36.dp),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    items(availableModels) { model ->

                        Button(
                            onClick = {
                                modelCards.add(
                                    ModelCardState(
                                        id = UUID.randomUUID().toString(),
                                        modelFile = model
                                    )
                                )
                            }
                        ) {

                            Text(
                                text = model
                            )
                        }
                    }
                }


            }
        }
    }
}