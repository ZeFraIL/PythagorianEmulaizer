# **יצירת כלי ויזואליזציה אינטראקטיבי למשפט פיתגורס ב-Android Studio**

## **מבוא**

**תפיסת האפליקציה:** אפליקציה זו אינה רק מחשבון, אלא הדגמה אינטראקטיבית של משפט פיתגורס. במקום נוסחאות מופשטות כמו `a² + b² = c²`, נוכיח חזותית שסכום שטחי הריבועים הבנויים על ניצבי משולש ישר-זווית שווה לשטח הריבוע הבנוי על היתר. המשתמש יכול לשנות את אורכי הניצבים ולהפעיל אנימציה שבה השטחים "זורמים" מהריבועים הקטנים אל הריבוע הגדול.

**יעדי למידה:** בתהליך יצירת אפליקציה זו, נלמד ונתרגל מושגי מפתח בפיתוח אנדרואיד:

*   **עבודה עם רכיבי UI:** `SeekBar`, `Button`, `TextView`.
*   **טיפול באירועים:** `OnClickListener` לכפתורים ו-`OnSeekBarChangeListener` לסליידרים.
*   **ציור מותאם אישית (Custom View):** יצירת רכיב View משלנו לציור גרפיקה באמצעות `Canvas` ו-`Paint`.
*   **יסודות האנימציה:** שימוש ב-`ValueAnimator` ליצירת מעברים חלקים.
*   **מחזור החיים של Activity ואינטראקציה בין רכיבים:** כיצד `Activity` מנהל `View` ומעביר אליו נתונים.
*   **גיאומטריה ומתמטיקה בסיסית בקוד:** יישום חישובים מתמטיים לציור צורות.

---

## **שלב 1: הגדרת פרויקט ויצירת ממשק**

בשלב זה, ניצור את הבסיס לאפליקציה שלנו: רכיבי הבקרה שהמשתמש יתקשר איתם.

### 1.1. עיצוב הממשק (`activity_main.xml`)

אנו משתמשים ב-`ConstraintLayout` כמכל הראשי, מכיוון שהוא מאפשר מיקום גמיש של אלמנטים ביחס זה לזה ולקצוות המסך.

**מה הוספנו:**
*   **`PythagoreanView`:** תופס את 60% העליונים של המסך. כל הציור יתבצע כאן.
*   **שני `SeekBar`ים (`seekbar_a`, `seekbar_b`):** מאפשרים למשתמש להגדיר באופן אינטראקטיבי את אורכי הניצבים A ו-B.
*   **שני `TextView`ים (`value_a`, `value_b`):** מציגים את הערכים המספריים שנבחרו בסליידרים.
*   **שני `Button`ים (`visualize_button`, `reset_button`):** כפתורים להפעלת האנימציה ולאיפוס למצב ההתחלתי. הם מקובצים ב-`LinearLayout` לנוחות.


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

    <!-- את הרכיב הזה ניצור בקרוב בעצמנו לציור -->
    <zeev.fraiman.pythagoreanheoremisualizer.PythagoreanView
        android:id="@+id/pythagorean_view"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/guideline" />

    <!-- קו מנחה המפריד בין אזור הציור לאזור הבקרה -->
    <androidx.constraintlayout.widget.Guideline
        android:id="@+id/guideline"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        app:layout_constraintGuide_percent="0.6" />

    <!-- אלמנטים לשליטה בניצב A -->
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

    <!-- אלמנטים לשליטה בניצב B -->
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

    <!-- קבוצת כפתורי "Visualize" ו-"Reset" -->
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

### 1.2. קישור לוגיקה לממשק (`MainActivity.java`)

כעת, נפיח חיים בפריסה שלנו. `MainActivity` יהיה אחראי לטיפול בפעולות המשתמש ולהעברת פקודות לרכיב הציור שלנו.

**שלבים עיקריים:**
1.  **הצהרת משתנים** עבור כל ה-Views שלנו.
2.  במתודה `onCreate`, **נאתחל** אותם באמצעות `findViewById`.
3.  **הגדרת מאזינים:**
    *   `setupSeekBarListeners`: מימוש `SeekBar.OnSeekBarChangeListener`. במתודה `onProgressChanged`, אנו מעדכנים את ה-`TextView` עם הערך הנוכחי וקוראים ל-`updatePythagoreanView()` כדי להעביר את הממדים החדשים לצייר שלנו. חשוב לבדוק `if (fromUser)` כדי שהלוגיקה הזו לא תפעל בשינויי סליידר פרוגרמטיים.
    *   `setupButtonListeners`: הקצאת `OnClickListener` לכפתורים. כפתור "Visualize" קורא ל-`startVisualization()` ב-View שלנו, ו-"Reset" קורא ל-`resetToInitialState()`.
4.  **מימוש מתודות עזר:**
    *   `updatePythagoreanView`: מקבל את הערכים הנוכחיים מהסליידרים ומעביר אותם ל-`PythagoreanView` שלנו.
    *   `resetToInitialState`: מתודה מרכזית המאפסת את הסליידרים, שדות הטקסט, ואת `PythagoreanView` עצמו למצב ההתחלתי.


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

    // קבוע למיקום ההתחלתי של הסליידרים
    private static final int INITIAL_PROGRESS = 50;

    // רכיבי UI
    private SeekBar seekbarA, seekbarB;
    private TextView valueA, valueB;
    private Button visualizeButton, resetButton;
    private PythagoreanView pythagoreanView; // הרכיב המותאם אישית שלנו לציור

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // מצא את כל ה-Views לפי ה-ID שלהם
        seekbarA = findViewById(R.id.seekbar_a);
        seekbarB = findViewById(R.id.seekbar_b);
        valueA = findViewById(R.id.value_a);
        valueB = findViewById(R.id.value_b);
        visualizeButton = findViewById(R.id.visualize_button);
        resetButton = findViewById(R.id.reset_button);
        pythagoreanView = findViewById(R.id.pythagorean_view);

        // הגדר את המצב ההתחלתי בעת ההפעלה
        resetToInitialState();

        // הגדר מאזינים לסליידרים ולכפתורים
        setupSeekBarListeners();
        setupButtonListeners();
    }

    private void setupSeekBarListeners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // הגב רק לשינויים שבוצעו על ידי המשתמש
                if (fromUser) {
                    if (seekBar.getId() == R.id.seekbar_a) {
                        valueA.setText(String.valueOf(progress));
                    } else if (seekBar.getId() == R.id.seekbar_b) {
                        valueB.setText(String.valueOf(progress));
                    }
                    // עדכן את הציור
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
        // כפתור "Visualize" מפעיל את האנימציה ב-PythagoreanView
        visualizeButton.setOnClickListener(v -> pythagoreanView.startVisualization());
        // כפתור "Reset" מאפס הכל למצב ההתחלתי
        resetButton.setOnClickListener(v -> resetToInitialState());
    }

    // מתודה לאיפוס האפליקציה למצבה ההתחלתי
    private void resetToInitialState() {
        // אפס את הסליידרים
        seekbarA.setProgress(INITIAL_PROGRESS);
        seekbarB.setProgress(INITIAL_PROGRESS);

        // עדכן את שדות הטקסט
        valueA.setText(String.valueOf(INITIAL_PROGRESS));
        valueB.setText(String.valueOf(INITIAL_PROGRESS));

        // עדכן את הציור עצמו (זה גם יאפס את האנימציה)
        updatePythagoreanView();
    }

    // מתודה המעבירה נתונים מ-MainActivity ל-PythagoreanView
    private void updatePythagoreanView() {
        float cathetusA = seekbarA.getProgress();
        float cathetusB = seekbarB.getProgress();
        pythagoreanView.setCathetusLengths(cathetusA, cathetusB);
    }
}
```

---

## **שלב 2: יצירת View מותאם אישית (`PythagoreanView`)**

זהו לב האפליקציה שלנו. רכיבים סטנדרטיים אינם יכולים לצייר משולשים ולהנפיש אותם, לכן אנו יוצרים אחד משלנו על ידי הרחבת המחלקה `View`.

### 2.1. מבנה המחלקה

*   **ירושה:** `public class PythagoreanView extends View`.
*   **בנאים:** עלינו לממש את שלושת הבנאים הסטנדרטיים כדי שניתן יהיה ליצור את ה-View הן מהקוד והן מפריסת XML. כולם קוראים למתודה הפנימית שלנו `init()`.
*   **`init()`:** מתודה להגדרה ראשונית. כאן אנו יוצרים אובייקטי `Paint`—ה"מברשות" שנשתמש בהן לציור. לכל צורה (קווים, ריבועים), אנו יוצרים מברשת משלה, ומגדירים לה צבע, סגנון (מילוי/קו), עובי וכו'.
*   **`onDraw(Canvas canvas)`:** המתודה החשובה ביותר. היא נקראת על ידי המערכת בכל פעם שה-View צריך להצטייר מחדש. כארגומנט, היא מקבלת אובייקט `Canvas`—ה"בד" שעליו נצייר באמצעות ה"מברשות" שלנו (`Paint`).

### 2.2. ציור צורות

בתוך `onDraw`, אנו מבצעים את הפעולות הבאות:
1.  **קבלת מידות ה-View:** `getWidth()` ו-`getHeight()`.
2.  **חישוב קואורדינטות:** מצא את מרכז אזור הציור וממנו, חשב את הקואורדינטות של קודקודי המשולש (`p1x`, `p1y`, `p2x`, `p2y` וכו').
3.  **יצירת נתיבים (`Path`):** לצורות מורכבות כמו משולשים וריבועים מסובבים, אנו משתמשים ב-`Path`. אנו "מזיזים את העט" לנקודת ההתחלה (`moveTo`), ואז "מציירים קווים" (`lineTo`) ו"סוגרים" את הנתיב (`close()`).
4.  **ציור על הבד:** קרא ל-`canvas.drawPath(path, paint)` כדי לרנדר את הנתיב שנוצר עם המברשת שנבחרה.

### 2.3. אנימציית ה"זרימה"

אנימציה היא למעשה ציור מחדש מהיר. `ValueAnimator` עוזר לנו לארגן תהליך זה.

1.  **`startVisualization()`:** במתודה זו, אנו יוצרים ומפעילים `ValueAnimator` שמשנה בצורה חלקה ערך מספרי מ-`0.0f` ל-`1.0f` במשך 6 שניות.
2.  **`addUpdateListener`:** אנו מוסיפים מאזין שייקרא בכל "טיק" של האנימציה.
3.  **`animationProgress`:** במאזין, אנו מקבלים את ערך האנימציה הנוכחי (מ-0 עד 1) ושומרים אותו במשתנה `animationProgress`.
4.  **`invalidate()`:** הצעד המכריע ביותר! אנו קוראים ל-`invalidate()`, מה שמאלץ את המערכת לקרוא שוב למתודה `onDraw`.
5.  **יישום `animationProgress` ב-`onDraw`:** ב-`onDraw`, אנו משתמשים ב-`animationProgress` כדי לשלוט בשקיפות (ערוץ אלפא) של הריבועים שלנו:
    *   **ריבועים על הניצבים:** `squareAPaint.setAlpha((int) (255 * (1 - animationProgress)))`. השקיפות שלהם משתנה מ-255 (אטום לחלוטין) ל-0 (שקוף לחלוטין).
    *   **ריבוע על היתר:** `squareCPaint.setAlpha((int) (255 * animationProgress))`. השקיפות שלו, לעומת זאת, משתנה מ-0 ל-255.

לפיכך, בכל פריים של האנימציה, ריבועים A ו-B הופכים מעט יותר שקופים, וריבוע C הופך מעט יותר נראה, מה שיוצר אפקט "זרימה".

### 2.4. קוד מלא עבור `PythagoreanView.java`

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
    private float animationProgress = 0f; // משתנה למעקב אחר התקדמות האנימציה (מ-0 עד 1)
    private ValueAnimator animator;

    // אחסן צבעי בסיס כדי למנוע אובדן שלהם בעת שינוי שקיפות
    private final int colorA = 0xFFE57373; // אדום
    private final int colorB = 0xFF64B5F6; // כחול
    private final int colorC = 0xFF81C784; // ירוק

    // בנאי View סטנדרטיים
    public PythagoreanView(Context context) { super(context); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs) { super(context, attrs); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); init(); }

    // מתודה לאתחול "מברשות"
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

    // מתודה לקבלת נתונים מ-MainActivity
    public void setCathetusLengths(float a, float b) {
        cathetusA = a * 2.5f; // הגדל את קנה המידה לנראות טובה יותר
        cathetusB = b * 2.5f;
        reset(); // אפס את האנימציה וצייר מחדש כאשר הגדלים משתנים
    }

    // מתודת איפוס אנימציה
    public void reset() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animationProgress = 0f;
        invalidate(); // הפעל ציור מחדש כדי להציג את המצב ההתחלתי
    }

    // מתודת התחלת אנימציה
    public void startVisualization() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000); // משך 6 שניות
        animator.setInterpolator(new LinearInterpolator()); // האנימציה פועלת במהירות קבועה
        animator.addUpdateListener(updatedAnimation -> {
            animationProgress = (float) updatedAnimation.getAnimatedValue();
            invalidate(); // צייר מחדש את ה-View בכל פריים של האנימציה
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas == null) return;

        // הגדר צבעים ושקיפות בהתאם להתקדמות האנימציה
        squareAPaint.setColor(colorA);
        squareBPaint.setColor(colorB);
        squareCPaint.setColor(colorC);

        // ככל ש-animationProgress גדול יותר, ריבועים A ו-B שקופים יותר
        squareAPaint.setAlpha((int) (255 * (1 - animationProgress)));
        squareBPaint.setAlpha((int) (255 * (1 - animationProgress)));
        // ככל ש-animationProgress גדול יותר, ריבוע C נראה יותר
        squareCPaint.setAlpha((int) (255 * animationProgress));

        // --- גיאומטריה וציור ---
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        // קודקודי משולש (זווית ישרה בנקודה p1)
        float p1x = centerX - cathetusB / 2f;
        float p1y = centerY + cathetusA / 2f;
        float p2x = p1x;
        float p2y = p1y - cathetusA;
        float p3x = p1x + cathetusB;
        float p3y = p1y;

        // צייר ריבוע A (על ניצב A)
        Path squareAPath = new Path();
        squareAPath.moveTo(p1x, p1y);
        squareAPath.lineTo(p2x, p2y);
        squareAPath.lineTo(p2x - cathetusA, p2y);
        squareAPath.lineTo(p1x - cathetusA, p1y);
        squareAPath.close();
        canvas.drawPath(squareAPath, squareAPaint); // מילוי
        canvas.drawPath(squareAPath, linePaint);  // קו

        // צייר ריבוע B (על ניצב B)
        Path squareBPath = new Path();
        squareBPath.moveTo(p1x, p1y);
        squareBPath.lineTo(p3x, p3y);
        squareBPath.lineTo(p3x, p3y + cathetusB);
        squareBPath.lineTo(p1x, p1y + cathetusB);
        squareBPath.close();
        canvas.drawPath(squareBPath, squareBPaint);
        canvas.drawPath(squareBPath, linePaint);

        // צייר ריבוע C (על היתר)
        Path squareCPath = new Path();
        squareCPath.moveTo(p2x, p2y);
        squareCPath.lineTo(p3x, p3y);
        float p4x = p3x + cathetusA; // זו הגיאומטריה המתוקנת לציור "כלפי חוץ"
        float p4y = p3y - cathetusB;
        float p5x = p2x + cathetusA;
        float p5y = p2y - cathetusB;
        squareCPath.lineTo(p4x, p4y);
        squareCPath.lineTo(p5x, p5y);
        squareCPath.close();
        canvas.drawPath(squareCPath, squareCPaint);
        canvas.drawPath(squareCPath, linePaint);

        // צייר את המשולש עצמו מעל הכל כדי שיהיה גלוי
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

## **סיכום**

יצרנו אפליקציה אינטראקטיבית שלמה מאפס, ועברנו מעיצוב ממשק לציור מותאם אישית ואנימציה. פרויקט זה הוא הדגמה מצוינת לאופן שבו ניתן לשלב כמה מושגים בסיסיים של ה-SDK של אנדרואיד כדי ליצור כלי חינוכי אינטואיטיבי ושימושי.

**נתיבים אפשריים להמשך פיתוח:**
*   מימוש "חיתוך" אמיתי של הריבועים לחלקים (פירוק פריגל) והנפשת תנועתם.
*   הוספת `EditText` כדי לאפשר הזנת ערכים מדויקים לאורכי הניצבים מהמקלדת.
*   הצגת הערכים המספריים של השטחים `a²`, `b²` ו-`c²` והצגה ש-`a² + b²` אכן שווה ל-`c²`.
*   שיפור הסגנון החזותי, הוספת צלליות, גרדיאנטים או אנימציות מורכבות יותר.
