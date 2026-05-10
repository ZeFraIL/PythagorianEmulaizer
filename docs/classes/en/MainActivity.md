# MainActivity Class Description

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** `Activity` (Main Control Screen)
*   **Purpose:** The central hub of the application. Here, the user interacts with settings (changing triangle side lengths) and triggers the visualization.
*   **Interaction:** Receives user input and passes it to `PythagoreanView` for rendering.

## 2. Variables (Class Fields)
| Name | Type | Purpose | Used in |
| :--- | :--- | :--- | :--- |
| `INITIAL_PROGRESS` | `int` | Default side length (50) | `resetToInitialState` |
| `seekbarA`, `seekbarB`| `SeekBar` | Sliders for choosing leg lengths | `onCreate`, `listeners` |
| `valueA`, `valueB` | `TextView` | Labels showing the current numbers | `listeners` |
| `visualizeButton` | `Button` | Button to start the animation | `listeners` |
| `pythagoreanView` | `PythagoreanView` | The geometry drawing area | `updatePythagoreanView` |

## 3. Class Methods

### Method: onCreate
*   **What it does:** Links Java code to XML, finds elements by ID, sets initial state, and attaches event listeners.

### Method: setupSeekBarListeners
*   **What it does:** Configures how the app reacts to sliders. When moved, it updates the text on screen and redraws the triangle immediately.

### Method: updatePythagoreanView
*   **What it does:** Takes current `SeekBar` values and sends them to the `pythagoreanView` component.

### Method: resetToInitialState
*   **What it does:** Returns all settings to the default value of 50.

## 4. UI Interaction
*   **SeekBar:** Used for data input. `onProgressChanged` triggers on every movement.
*   **Button:** Handles clicks via `setOnClickListener`.

## 5. General Logic
User moves sliders -> Variables update -> Graphics component is commanded to "Redraw with new sizes" -> User clicks "Visualize" -> Animation starts.

## 6. Simplified Explanation
This is the **remote control**. You have sliders to change sizes and buttons for "Start" and "Reset". The remote itself doesn't draw anything, but it tells the "screen" (`PythagoreanView`) exactly what to show right now.
