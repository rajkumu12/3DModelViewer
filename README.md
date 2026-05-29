# 3D Model Viewer – Android Assignment

## Overview

This project is a single-activity Android application built using Kotlin and Jetpack Compose. The application allows users to load and interact with multiple GLB (3D model) files directly on the screen.

### Features

* Load multiple GLB models dynamically
* Display multiple models simultaneously
* Drag model containers anywhere on the screen
* Resize model containers
* Toggle interaction mode per model
* Rotate and zoom models in interaction mode
* Remove models using a close button
* Single Activity architecture

---

## Technical Stack

* Language: Kotlin
* UI Framework: Jetpack Compose
* 3D Rendering Library: SceneView
* Minimum SDK: 24

---

## Why SceneView?

SceneView was selected because it provides:

* Native GLB model support
* Jetpack Compose integration
* Simplified 3D scene management
* Built-in camera manipulation capabilities
* Faster development compared to building directly on low-level rendering APIs

The library allowed the project to focus on interaction and usability while maintaining smooth 3D rendering performance.

---

## Architecture

The application follows a Single Activity architecture.

Each loaded model is represented by an independent model container that contains:

* SceneView renderer
* Interaction toggle button
* Close button
* Drag and resize functionality

State is managed using Jetpack Compose state holders, ensuring each model maintains its own:

* Position
* Size
* Interaction mode

---

## Implemented Features

### Model Loading

Users can select models from a horizontal picker at the bottom of the screen.

Supported format:

* GLB (.glb)

Multiple models can be added and displayed simultaneously.

### Normal Mode

In normal mode:

* Model container can be dragged around the screen
* Model container can be resized

### Interaction Mode

In interaction mode:

* Users can rotate the 3D model
* Users can zoom the 3D model

Container dragging is disabled while interacting with the model to prevent gesture conflicts.

### Model Removal

Each model container contains a close button that removes the model from the screen.

---

## Performance Considerations

The following optimizations were applied:

* Single Activity architecture
* On-demand model loading
* Compose state isolation per model
* Efficient UI recomposition
* No unnecessary background processing
* Models instantiated only when requested by the user

---

## Trade-offs

To simplify independent gesture handling and interaction mode separation, each model is rendered within its own container.

A future optimization would be implementing a shared rendering scene with advanced model selection and gesture routing, reducing rendering overhead when many models are displayed simultaneously.

---

## Future Improvements

* Pinch-to-resize support
* Advanced model selection
* Shared scene rendering architecture
* Improved animations and transitions
* Enhanced gesture controls

---

## Known Limitations

* Container resizing currently uses explicit resize controls.
* Rendering multiple models simultaneously may consume additional resources on very low-end devices.
* Further optimization is possible using a shared rendering scene architecture.

---

## Running the Project

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run on an Android device or emulator running Android API 24 or higher.

---

## Submission Contents

* Source Code (GitHub Repository)
* Signed APK
* Video Walkthrough
* README Documentation
