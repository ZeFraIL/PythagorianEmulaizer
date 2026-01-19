# **Creating an Interactive Pythagorean Theorem Visualizer in Android Studio**

## **Introduction**

**Application Concept:** This application is not just a calculator, but an interactive demonstration of the Pythagorean theorem. Instead of abstract formulas like `a² + b² = c²`, we will visually prove that the sum of the areas of the squares built on the legs of a right triangle is equal to the area of the square built on the hypotenuse. The user can change the lengths of the legs and start an animation where the areas "flow" from the smaller squares into the larger one.

**Learning Objectives:** In the process of creating this application, we will learn and practice key concepts of Android development:

*   **Working with UI components:** `SeekBar`, `Button`, `TextView`.
*   **Event handling:** `OnClickListener` for buttons and `OnSeekBarChangeListener` for sliders.
*   **Custom Drawing (Custom View):** Creating your own View component to draw graphics using `Canvas` and `Paint`.
*   **Animation Basics:** Using `ValueAnimator` to create smooth transitions.
*   **Activity Lifecycle and Component Interaction:** How an `Activity` manages a `View` and passes data to it.
*   **Basic Geometry and Math in Code:** Applying mathematical calculations to draw shapes.

---

## **Stage 1: Project Setup and Interface Creation**

At this stage, we will create the foundation of our application: the controls with which the user will interact.

### 1.1. Interface Design (`activity_main.xml`)

We use `ConstraintLayout` as the main container, as it allows for flexible positioning of elements relative to each other and the screen edges.

**What we added:**
*   **`PythagoreanView`:** Occupies the top 60% of the screen. All drawing will happen here.
*   **Two `SeekBar`s (`seekbar_a`, `seekbar_b`):** Allow the user to interactively set the lengths of legs A and B.
*   **Two `TextView`s (`value_a`, `value_b`):** Display the numerical values selected on the sliders.
*   **Two `Button`s (`visualize_button`, `reset_button`):** Buttons to start the animation and reset to the initial state. They are grouped in a `LinearLayout` for convenience.


```xml
<!-- C:/Users/zeevf/AndroidStudioProjects/Pythagoreanheoremisualizer/app/src/main/res/layout/activity_main.xml -->
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <!-- We will soon create this component ourselves for drawing -->
    <zeev.fraiman.pythagoreanheoremisualizer.PythagoreanView
        android:id="@+id/pythagorean_view"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/guideline" />

    <!-- A guideline separating the drawing area from the control area -->
    <androidx.constraintlayout.widget.Guideline
        android:id="@+id/guideline"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        app:layout_constraintGuide_percent="0.6" />

    <!-- Elements for controlling leg A -->
    <TextView
        android:id="@+id/label_a"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Cathetus A:"
        android:layout_marginStart="16dp"
        android:layout_marginTop="16dp"
        app:layout_constraintTop_toBottomOf="@id/guideline"
        app:layout_constraintStart_toStartOf="parent" />

    <TextView
        android:id="@+id/value_a"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="8dp"
        tools:text="50"
        app:layout_constraintStart_toEndOf="@id/label_a"
        app:layout_constraintBaseline_toBaselineOf="@id/label_a"/>

    <SeekBar
        android:id="@+id/seekbar_a"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginStart="16dp"
        android:layout_marginEnd="16dp"
        android:max="100"
        android:progress="50"
        app:layout_constraintTop_toBottomOf="@id/label_a"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <!-- Elements for controlling leg B -->
    <TextView
        android:id="@+id/label_b"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Cathetus B:"
        android:layout_marginStart="16dp"
        android:layout_marginTop="16dp"
        app:layout_constraintTop_toBottomOf="@id/seekbar_a"
        app:layout_constraintStart_toStartOf="parent" />

    <TextView
        android:id="@+id/value_b"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="8dp"
        tools:text="50"
        app:layout_constraintStart_toEndOf="@id/label_b"
        app:layout_constraintBaseline_toBaselineOf="@id/label_b"/>

    <SeekBar
        android:id="@+id/seekbar_b"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginStart="16dp"
        android:layout_marginEnd="16dp"
        android:max="100"
        android:progress="50"
        app:layout_constraintTop_toBottomOf="@id/label_b"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <!-- Group of "Visualize" and "Reset" buttons -->
    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        app:layout_constraintTop_toBottomOf="@+id/seekbar_b"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toBottomOf="parent">

        <Button
            android:id="@+id/visualize_button"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginEnd="8dp"
            android:text="Visualize" />

        <Button
            android:id="@+id/reset_button"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginStart="8dp"
            android:text="Reset" />
    </LinearLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
```

### 1.2. Linking Logic to the Interface (`MainActivity.java`)

Now, let's bring our layout to life. `MainActivity` will be responsible for handling user actions and passing commands to our drawing component.

**Main steps:**
1.  **Declare variables** for all our Views.
2.  In the `onCreate` method, **initialize** them using `findViewById`.
3.  **Set up listeners:**
    *   `setupSeekBarListeners`: Implement `SeekBar.OnSeekBarChangeListener`. In the `onProgressChanged` method, we update the `TextView` with the current value and call `updatePythagoreanView()` to pass the new dimensions to our drawer. It's important to check `if (fromUser)` so that this logic doesn't trigger on programmatic slider changes.
    *   `setupButtonListeners`: Assign `OnClickListener` for the buttons. The "Visualize" button calls `startVisualization()` on our View, and "Reset" calls `resetToInitialState()`.
4.  **Implement helper methods:**
    *   `updatePythagoreanView`: Gets the current values from the sliders and passes them to our `PythagoreanView`.
    *   `resetToInitialState`: A centralized method that resets the sliders, text fields, and the `PythagoreanView` itself to the initial state.


```java
// C:/Users/zeevf/AndroidStudioProjects/Pythagoreanheoremisualizer/app/src/main/java/zeev/fraiman/pythagoreanheoremisualizer/MainActivity.java
package zeev.fraiman.pythagoreanheoremisualizer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Constant for the initial position of the sliders
    private static final int INITIAL_PROGRESS = 50;

    // UI components
    private SeekBar seekbarA, seekbarB;
    private TextView valueA, valueB;
    private Button visualizeButton, resetButton;
    private PythagoreanView pythagoreanView; // Our custom component for drawing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find all Views by their ID
        seekbarA = findViewById(R.id.seekbar_a);
        seekbarB = findViewById(R.id.seekbar_b);
        valueA = findViewById(R.id.value_a);
        valueB = findViewById(R.id.value_b);
        visualizeButton = findViewById(R.id.visualize_button);
        resetButton = findViewById(R.id.reset_button);
        pythagoreanView = findViewById(R.id.pythagorean_view);

        // Set the initial state on startup
        resetToInitialState();

        // Set up listeners for sliders and buttons
        setupSeekBarListeners();
        setupButtonListeners();
    }

    private void setupSeekBarListeners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // React only to changes made by the user
                if (fromUser) {
                    if (seekBar.getId() == R.id.seekbar_a) {
                        valueA.setText(String.valueOf(progress));
                    } else if (seekBar.getId() == R.id.seekbar_b) {
                        valueB.setText(String.valueOf(progress));
                    }
                    // Update the drawing
                    updatePythagoreanView();
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        seekbarA.setOnSeekBarChangeListener(listener);
        seekbarB.setOnSeekBarChangeListener(listener);
    }

    private void setupButtonListeners() {
        // "Visualize" button starts the animation in PythagoreanView
        visualizeButton.setOnClickListener(v -> pythagoreanView.startVisualization());
        // "Reset" button resets everything to the initial state
        resetButton.setOnClickListener(v -> resetToInitialState());
    }

    // Method to reset the application to its initial state
    private void resetToInitialState() {
        // Reset the sliders
        seekbarA.setProgress(INITIAL_PROGRESS);
        seekbarB.setProgress(INITIAL_PROGRESS);

        // Update the text fields
        valueA.setText(String.valueOf(INITIAL_PROGRESS));
        valueB.setText(String.valueOf(INITIAL_PROGRESS));

        // Update the drawing itself (this will also reset the animation)
        updatePythagoreanView();
    }

    // Method that passes data from MainActivity to PythagoreanView
    private void updatePythagoreanView() {
        float cathetusA = seekbarA.getProgress();
        float cathetusB = seekbarB.getProgress();
        pythagoreanView.setCathetusLengths(cathetusA, cathetusB);
    }
}
```

---

## **Stage 2: Creating a Custom View (`PythagoreanView`)**

This is the heart of our application. Standard components can't draw triangles and animate them, so we create our own by extending the `View` class.

### 2.1. Class Structure

*   **Inheritance:** `public class PythagoreanView extends View`.
*   **Constructors:** We must implement the three standard constructors so the View can be created from both code and XML layout. They all call our internal `init()` method.
*   **`init()`:** A method for initial setup. Here we create `Paint` objects—the "brushes" we'll use for drawing. For each shape (lines, squares), we create its own brush, setting its color, style (fill/stroke), width, etc.
*   **`onDraw(Canvas canvas)`:** The most important method. It is called by the system whenever the View needs to be redrawn. As an argument, it receives a `Canvas` object—the "canvas" on which we will draw using our "brushes" (`Paint`).

### 2.2. Drawing Shapes

Inside `onDraw`, we perform the following actions:
1.  **Get View dimensions:** `getWidth()` and `getHeight()`.
2.  **Calculate coordinates:** Find the center of the drawing area and from it, calculate the coordinates of the triangle's vertices (`p1x`, `p1y`, `p2x`, `p2y`, etc.).
3.  **Create paths (`Path`):** For complex shapes like triangles and rotated squares, we use `Path`. We "move the pen" to the starting point (`moveTo`), then "draw lines" (`lineTo`) and "close" the path (`close()`).
4.  **Draw on the canvas:** Call `canvas.drawPath(path, paint)` to render the created path with the selected brush.

### 2.3. The "Flow" Animation

Animation is essentially rapid redrawing. `ValueAnimator` helps us organize this process.

1.  **`startVisualization()`:** In this method, we create and start a `ValueAnimator` that smoothly changes a numerical value from `0.0f` to `1.0f` over 6 seconds.
2.  **`addUpdateListener`:** We add a listener that will be called on every "tick" of the animation.
3.  **`animationProgress`:** In the listener, we get the current animation value (from 0 to 1) and save it to the `animationProgress` variable.
4.  **`invalidate()`:** The most crucial step! We call `invalidate()`, which forces the system to call the `onDraw` method again.
5.  **Applying `animationProgress` in `onDraw`:** In `onDraw`, we use `animationProgress` to control the transparency (alpha channel) of our squares:
    *   **Squares on the legs:** `squareAPaint.setAlpha((int) (255 * (1 - animationProgress)))`. Their transparency changes from 255 (fully opaque) to 0 (fully transparent).
    *   **Square on the hypotenuse:** `squareCPaint.setAlpha((int) (255 * animationProgress))`. Its transparency, conversely, changes from 0 to 255.

Thus, on each frame of the animation, squares A and B become slightly more transparent, and square C becomes slightly more visible, creating a "flow" effect.

### 2.4. Full Code for `PythagoreanView.java`

```java
// C:/Users/zeevf/AndroidStudioProjects/Pythagoreanheoremisualizer/app/src/main/java/zeev/fraiman/pythagoreanheoremisualizer/PythagoreanView.java
package zeev.fraiman.pythagoreanheoremisualizer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

import androidx.annotation.Nullable;

public class PythagoreanView extends View {

    private Paint linePaint, squareAPaint, squareBPaint, squareCPaint;
    private float cathetusA = 150f;
    private float cathetusB = 150f;
    private float animationProgress = 0f; // Variable to track animation progress (from 0 to 1)
    private ValueAnimator animator;

    // Store base colors to prevent losing them when changing transparency
    private final int colorA = 0xFFE57373; // Red
    private final int colorB = 0xFF64B5F6; // Blue
    private final int colorC = 0xFF81C784; // Green

    // Standard View constructors
    public PythagoreanView(Context context) { super(context); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs) { super(context, attrs); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); init(); }

    // Method for initializing "brushes"
    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.BLACK);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeWidth(5f);

        squareAPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareAPaint.setColor(colorA);
        squareAPaint.setStyle(Paint.Style.FILL);

        squareBPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareBPaint.setColor(colorB);
        squareBPaint.setStyle(Paint.Style.FILL);

        squareCPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareCPaint.setColor(colorC);
        squareCPaint.setStyle(Paint.Style.FILL);
    }

    // Method for receiving data from MainActivity
    public void setCathetusLengths(float a, float b) {
        cathetusA = a * 2.5f; // Increase the scale for better visibility
        cathetusB = b * 2.5f;
        reset(); // Reset the animation and redraw when sizes change
    }

    // Animation reset method
    public void reset() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animationProgress = 0f;
        invalidate(); // Trigger a redraw to show the initial state
    }

    // Animation start method
    public void startVisualization() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000); // Duration 6 seconds
        animator.setInterpolator(new LinearInterpolator()); // The animation runs at a constant speed
        animator.addUpdateListener(updatedAnimation -> {
            animationProgress = (float) updatedAnimation.getAnimatedValue();
            invalidate(); // Redraw the View on each animation frame
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas == null) return;

        // Set colors and transparency according to the animation progress
        squareAPaint.setColor(colorA);
        squareBPaint.setColor(colorB);
        squareCPaint.setColor(colorC);

        // The greater animationProgress, the more transparent squares A and B
        squareAPaint.setAlpha((int) (255 * (1 - animationProgress)));
        squareBPaint.setAlpha((int) (255 * (1 - animationProgress)));
        // The greater animationProgress, the more visible square C
        squareCPaint.setAlpha((int) (255 * animationProgress));

        // --- Geometry and Drawing ---
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        // Triangle vertices (right angle at point p1)
        float p1x = centerX - cathetusB / 2f;
        float p1y = centerY + cathetusA / 2f;
        float p2x = p1x;
        float p2y = p1y - cathetusA;
        float p3x = p1x + cathetusB;
        float p3y = p1y;

        // Draw square A (on leg A)
        Path squareAPath = new Path();
        squareAPath.moveTo(p1x, p1y);
        squareAPath.lineTo(p2x, p2y);
        squareAPath.lineTo(p2x - cathetusA, p2y);
        squareAPath.lineTo(p1x - cathetusA, p1y);
        squareAPath.close();
        canvas.drawPath(squareAPath, squareAPaint); // Fill
        canvas.drawPath(squareAPath, linePaint);  // Stroke

        // Draw square B (on leg B)
        Path squareBPath = new Path();
        squareBPath.moveTo(p1x, p1y);
        squareBPath.lineTo(p3x, p3y);
        squareBPath.lineTo(p3x, p3y + cathetusB);
        squareBPath.lineTo(p1x, p1y + cathetusB);
        squareBPath.close();
        canvas.drawPath(squareBPath, squareBPaint);
        canvas.drawPath(squareBPath, linePaint);

        // Draw square C (on the hypotenuse)
        Path squareCPath = new Path();
        squareCPath.moveTo(p2x, p2y);
        squareCPath.lineTo(p3x, p3y);
        float p4x = p3x + cathetusA; // This is the corrected geometry for drawing "outward"
        float p4y = p3y - cathetusB;
        float p5x = p2x + cathetusA;
        float p5y = p2y - cathetusB;
        squareCPath.lineTo(p4x, p4y);
        squareCPath.lineTo(p5x, p5y);
        squareCPath.close();
        canvas.drawPath(squareCPath, squareCPaint);
        canvas.drawPath(squareCPath, linePaint);

        // Draw the triangle itself on top of everything so it's visible
        Path trianglePath = new Path();
        trianglePath.moveTo(p1x, p1y);
        trianglePath.lineTo(p2x, p2y);
        trianglePath.lineTo(p3x, p3y);
        trianglePath.close();
        canvas.drawPath(trianglePath, linePaint);
    }
}
```

---

## **Conclusion**

We have created a complete interactive application from scratch, going from interface design to custom drawing and animation. This project is an excellent demonstration of how a few basic concepts of the Android SDK can be combined to create an intuitive and useful educational tool.

**Possible paths for further development:**
*   Implement a "true" slicing of the squares into fragments (Perigal's dissection) and animate their movement.
*   Add `EditText` to allow entering exact values for the leg lengths from the keyboard.
*   Display the numerical values of the areas `a²`, `b²`, and `c²` and show that `a² + b²` indeed equals `c²`.
*   Improve the visual style, add shadows, gradients, or more complex animations.

