# StartActivity Class Description

## 1. General Information
*   **Class Name:** `StartActivity`
*   **Type:** `Activity` (Application Screen)
*   **Purpose:** Acts as a **Splash Screen**. It is the first screen the user sees upon launching. it displays a welcome interface for a few seconds and then automatically transitions to the main application screen.
*   **Interaction:** Launches `MainActivity` and finishes itself.

## 2. Variables (Class Fields)
This class does not have global class-level variables; all actions occur within local methods.

## 3. Class Methods

### Method: onCreate
*   **Type:** `protected`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Object containing data to restore screen state after rotation or closing. |
*   **What it does:**
    1.  Calls the parent's base constructor.
    2.  Enables `EdgeToEdge` mode (stretching the UI under system bars).
    3.  Sets the layout from the XML file `activity_start`.
    4.  Configures window insets so UI elements don't overlap system buttons.
    5.  Starts a `CountDownTimer` for 3 seconds (3000 ms).

### Method: onFinish (inside the timer)
*   **Type:** `public`
*   **What it does:**
    1.  Creates an **Intent**—a special object telling the system: "I want to move from `StartActivity` to `MainActivity`".
    2.  Starts the transition using `startActivity(go)`.
    3.  Calls `finish()` to remove the splash screen from memory.

## 4. Lifecycle (Activity)
*   **onCreate():** Called at the very beginning to initialize the screen and start the timer.

## 5. UI Interaction
*   Uses `activity_start.xml` layout.
*   Connected via `setContentView`.

## 6. General Logic
The app opens, shows a splash screen, waits for 3 seconds, and then automatically switches the user to the functional main screen.

## 7. Simplified Explanation
Imagine this is a **book cover**. When you pick up a book, you first see the cover with the title. After a moment, you open it to the first page. `StartActivity` is that cover that "opens" itself automatically after 3 seconds to show the main content.
