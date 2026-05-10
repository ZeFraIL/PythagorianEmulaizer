📱 Android App Documentation: Pythagorean Theorem Visualizer
________________________________________
🧾 General Information
Project Name:
Pythagorean Theorem Visualizer
Author(s):
Zeev Fraiman
Date:
May 2024
Language:
Java
Development Environment:
Android Studio
Android Version (minSdk / targetSdk):
28 / 36
________________________________________
🎯 Project Goals
•	What problem does the app solve: Visualizes the Pythagorean theorem ($a^2 + b^2 = c^2$) by showing the areas of squares built on the legs and the hypotenuse.
•	Why is this task important: Helps students visually understand the geometric meaning of the theorem.
•	Target audience: Schoolchildren, students, math teachers.
________________________________________
📌 App Requirements
Functional Requirements
•	Input leg lengths using sliders (SeekBar).
•	Dynamic resizing of the triangle and squares.
•	Animation of area transition (visualizing that the sum of the areas of the legs equals the area of the hypotenuse).
Non-functional Requirements
•	Performance: Smooth rendering on Canvas.
•	Usability: Intuitive interface with instant feedback.
•	Reliability: Stable operation when parameters change.
________________________________________
🧠 General Architecture
•	Chosen approach:
–	MVC (Model-View-Controller)
•	Why was it chosen: For a simple application with custom drawing, this pattern provides separation between control logic (Activity) and display logic (Custom View).
•	Main system components:
    - StartActivity: Splash Screen.
    - MainActivity: Controller handling user input.
    - PythagoreanView: Custom component for drawing graphics on Canvas.
________________________________________
🧩 UML Diagram
[StartActivity] --(Intent)--> [MainActivity]
[MainActivity] --(Update Data)--> [PythagoreanView]
________________________________________
Explanation:
- The package structure is flat as the project is small.
- This helps in quick navigation and easy portability of components.
________________________________________
🧩 Detailed Class Description
📌 Class: MainActivity
Role: Main control screen.
Responsibility: UI initialization, handling SeekBar and button events.
Main methods:
- onCreate(): Edge-to-Edge setup and view binding.
- setupSeekBarListeners(): Handling leg value changes.
- updatePythagoreanView(): Passing data to the custom View.
Interaction with other classes: Manages PythagoreanView.

📌 Class: StartActivity
Role: Splash Screen.
Responsibility: Displaying the logo/name for 3 seconds before launching the main screen.

📌 Class: PythagoreanView
Role: App's graphics engine.
Responsibility: Geometry drawing and animation execution.
Main methods:
- onDraw(): Drawing the triangle and squares.
- startVisualization(): Running the alpha-change animation.
________________________________________
🔄 App Workflow Diagram
Scenario: User launches the app -> Sees splash screen -> Main screen opens -> User moves sliders -> Triangle changes shape -> User clicks "Visualize" -> Animation shows the area transition.
________________________________________
🎨 UI/UX Analysis
•	Why the interface is designed this way: Minimalism to avoid distraction from the mathematical essence.
•	Principles used:
–	Simplicity: Minimum buttons.
–	Logic: Sliders next to corresponding values.
–	Accessibility: Contrast colors for different elements (red, blue, green).
•	What can be improved: Add real-time area calculation text labels.
________________________________________
⚙️ Thread Management
Description:
- Used:
    - ValueAnimator (internally uses Handler/Choreographer for smooth UI-thread animation).
    - CountDownTimer in StartActivity.
•	Why this method: Standard Android tools for UI animations and delays.
•	Prevention:
–	Freezing (ANR): Calculations are trivial and executed instantly.
–	Memory leaks: Animations stop when View is destroyed.
________________________________________
💾 Data Handling
•	Where is data stored: In memory (class variables).
•	Why this method: App state is temporary and doesn't require persistence between sessions.
________________________________________
🌐 Networking
•	No networking. The app is fully offline.
________________________________________
🔐 Security (Basic Level)
•	No sensitive data involved.
________________________________________
🧪 Testing
•	Manual testing on various screen configurations.
________________________________________
🐞 Error Handling
•	SeekBar limits (0-100) prevent invalid geometric calculations.
________________________________________
⚡ Performance
•	Canvas hardware acceleration.
•	onDraw optimization (no object allocation inside the draw loop).
________________________________________
🚀 Scalability
•	Adding other theorems (e.g., Law of Cosines).
•	Exporting visualization screenshots.
•	Dark theme support.
________________________________________
📊 Project Self-Assessment
Criterion | Rating (1–10)
--- | ---
Architecture | 8
Code | 9
UI/UX | 8
Reliability | 10
Overall Level | 9
________________________________________
🏁 Conclusion
•	What worked best: Smooth area transition visualization.
•	What was challenging: Calculating coordinates for squares rotated relative to the hypotenuse.
•	Skills acquired: Custom View, Canvas, Path, and ValueAnimator.
