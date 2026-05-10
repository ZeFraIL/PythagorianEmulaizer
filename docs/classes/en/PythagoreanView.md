# PythagoreanView Class Description

## 1. General Information
*   **Class Name:** `PythagoreanView`
*   **Type:** `Custom View` (User Graphic Component)
*   **Purpose:** Responsible for mathematical coordinate calculations and the actual drawing of geometric shapes (triangle and squares) on the screen. It implements the Pythagorean theorem animation.
*   **Interaction:** Acts as a tool for `MainActivity`.

## 2. Variables (Class Fields)
| Name | Type | Purpose |
| :--- | :--- | :--- |
| `linePaint` | `Paint` | "Brush" for drawing outlines (black) |
| `squareAPaint`... | `Paint` | Brushes for filling squares (Red, Blue, Green) |
| `cathetusA`, `cathetusB` | `float` | Triangle leg lengths |
| `animationProgress` | `float` | Number from 0 to 1 representing animation progress |
| `animator` | `ValueAnimator` | The engine that smoothly changes numbers over time |

## 3. Class Methods

### Method: onDraw
*   **What it does:** 
    1. Calculates color transparency based on `animationProgress`.
    2. Computes coordinates for 3 triangle vertices at screen center.
    3. Calculates vertices for 3 squares attached to the sides.
    4. Draws shapes using **Path** and brushes on the **Canvas**.
*   **Feature:** This method is called frequently (up to 60 times/sec). Avoid creating new objects here to prevent "lag".

### Method: startVisualization
*   **What it does:** Starts a timer (`ValueAnimator`) that smoothly changes `animationProgress` from 0 to 1 over 6 seconds. Calls `invalidate()` to force screen updates.

### Important Tips and Best Practices
*   **Performance:** In the current code, `Path` objects are created directly inside the `onDraw` method. In Android development, this is considered a "bad practice" because `onDraw` is called many times per second.
*   **Improvement:** It is recommended to create `Path` objects once (in the `init` method or when sizes change) and reuse them by calling `reset()`. This saves memory and makes the animation even smoother.

*   **Canvas:** The virtual "paper" we draw on.
*   **Paint:** The "brush" holding color, stroke width, and style.
*   **Path:** A series of connected lines forming a shape.
*   **Invalidate:** A command to Android: "This component is outdated, redraw it ASAP".

## 5. Simplified Explanation
This is a **draftsman with a set of markers**. `MainActivity` tells him: "Draw a triangle with sides 30 and 40". The draftsman takes his ruler, finds the center of the paper, and draws. When "Start" is pressed, the draftsman begins redrawing the picture very quickly, slightly changing the ink's transparency each time until one color replaces another.
