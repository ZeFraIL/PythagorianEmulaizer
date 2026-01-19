# **Создание Интерактивного Визуализатора Теоремы Пифагора в Android Studio**

## **Введение**

**Концепция приложения:** Это приложение — не просто калькулятор, а интерактивная демонстрация теоремы Пифагора. Вместо абстрактных формул `a² + b² = c²` мы визуально докажем, что сумма площадей квадратов, построенных на катетах, равна площади квадрата, построенного на гипотенузе. Пользователь сможет менять длины катетов и запускать анимацию, в которой площади «перетекают» из малых квадратов в большой.

**Цели обучения:** В процессе создания этого приложения мы изучим и закрепим на практике ключевые концепции Android-разработки:

*   **Работа с UI-компонентами:** `SeekBar`, `Button`, `TextView`.
*   **Обработка событий:** `OnClickListener` для кнопок и `OnSeekBarChangeListener` для ползунков.
*   **Кастомное рисование (Custom View):** Создание собственного View-компонента для отрисовки графики с помощью `Canvas` и `Paint`.
*   **Основы анимации:** Использование `ValueAnimator` для создания плавных переходов.
*   **Жизненный цикл Activity и взаимодействие компонентов:** Как `Activity` управляет `View` и передает в него данные.
*   **Базовая геометрия и математика в коде:** Применение математических расчетов для отрисовки фигур.

---

## **Этап 1: Настройка Проекта и Создание Интерфейса**

На этом этапе мы создадим основу нашего приложения: элементы управления, с которыми будет взаимодействовать пользователь.

### 1.1. Проектирование интерфейса (`activity_main.xml`)

Мы используем `ConstraintLayout` как основной контейнер, т.к. он позволяет гибко располагать элементы относительно друг друга и краев экрана.

**Что мы добавили:**
*   **`PythagoreanView`:** Занимает верхние 60% экрана. Здесь будет происходить все рисование.
*   **Два `SeekBar` (`seekbar_a`, `seekbar_b`):** Позволяют пользователю интерактивно задавать длины катетов A и B.
*   **Два `TextView` (`value_a`, `value_b`):** Отображают числовые значения, выбранные на ползунках.
*   **Два `Button` (`visualize_button`, `reset_button`):** Кнопки для запуска анимации и сброса к начальному состоянию. Они сгруппированы в `LinearLayout` для удобства.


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

    <!-- Этот компонент мы скоро создадим сами для рисования -->
    <zeev.fraiman.pythagoreanheoremisualizer.PythagoreanView
        android:id="@+id/pythagorean_view"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/guideline" />

    <!-- Направляющая линия, отделяющая зону рисования от зоны управления -->
    <androidx.constraintlayout.widget.Guideline
        android:id="@+id/guideline"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        app:layout_constraintGuide_percent="0.6" />

    <!-- Элементы для управления катетом A -->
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

    <!-- Элементы для управления катетом B -->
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

    <!-- Группа кнопок "Visualize" и "Reset" -->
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

### 1.2. Связывание логики с интерфейсом (`MainActivity.java`)

Теперь "оживим" наш макет. `MainActivity` будет отвечать за обработку действий пользователя и передачу команд нашему компоненту для рисования.

**Основные шаги:**
1.  **Объявляем переменные** для всех наших View.
2.  В методе `onCreate` **инициализируем** их с помощью `findViewById`.
3.  **Настраиваем слушателей:**
    *   `setupSeekBarListeners`: Реализуем `SeekBar.OnSeekBarChangeListener`. В методе `onProgressChanged` мы обновляем `TextView` с текущим значением и вызываем `updatePythagoreanView()`, чтобы передать новые размеры в наш рисовальщик. Важно проверять `if (fromUser)`, чтобы эта логика не срабатывала при программном изменении ползунков.
    *   `setupButtonListeners`: Назначаем `OnClickListener` для кнопок. Кнопка "Visualize" вызывает `startVisualization()` у нашего View, а "Reset" — `resetToInitialState()`.
4.  **Реализуем вспомогательные методы:**
    *   `updatePythagoreanView`: Получает текущие значения с ползунков и передает их в наш `PythagoreanView`.
    *   `resetToInitialState`: Централизованный метод, который сбрасывает ползунки, текстовые поля и сам `PythagoreanView` в начальное состояние.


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

    // Константа для начального положения ползунков
    private static final int INITIAL_PROGRESS = 50;

    // UI-компоненты
    private SeekBar seekbarA, seekbarB;
    private TextView valueA, valueB;
    private Button visualizeButton, resetButton;
    private PythagoreanView pythagoreanView; // Наш кастомный компонент для рисования

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим все View по их ID
        seekbarA = findViewById(R.id.seekbar_a);
        seekbarB = findViewById(R.id.seekbar_b);
        valueA = findViewById(R.id.value_a);
        valueB = findViewById(R.id.value_b);
        visualizeButton = findViewById(R.id.visualize_button);
        resetButton = findViewById(R.id.reset_button);
        pythagoreanView = findViewById(R.id.pythagorean_view);

        // Устанавливаем начальное состояние при старте
        resetToInitialState();

        // Настраиваем слушателей для ползунков и кнопок
        setupSeekBarListeners();
        setupButtonListeners();
    }

    private void setupSeekBarListeners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Реагируем только на изменения, сделанные пользователем
                if (fromUser) {
                    if (seekBar.getId() == R.id.seekbar_a) {
                        valueA.setText(String.valueOf(progress));
                    } else if (seekBar.getId() == R.id.seekbar_b) {
                        valueB.setText(String.valueOf(progress));
                    }
                    // Обновляем рисунок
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
        // Кнопка "Visualize" запускает анимацию в PythagoreanView
        visualizeButton.setOnClickListener(v -> pythagoreanView.startVisualization());
        // Кнопка "Reset" сбрасывает всё в начальное состояние
        resetButton.setOnClickListener(v -> resetToInitialState());
    }

    // Метод для сброса приложения в исходное состояние
    private void resetToInitialState() {
        // Сбрасываем ползунки
        seekbarA.setProgress(INITIAL_PROGRESS);
        seekbarB.setProgress(INITIAL_PROGRESS);

        // Обновляем текстовые поля
        valueA.setText(String.valueOf(INITIAL_PROGRESS));
        valueB.setText(String.valueOf(INITIAL_PROGRESS));

        // Обновляем сам рисунок (это также сбросит анимацию)
        updatePythagoreanView();
    }

    // Метод, который передает данные из MainActivity в PythagoreanView
    private void updatePythagoreanView() {
        float cathetusA = seekbarA.getProgress();
        float cathetusB = seekbarB.getProgress();
        pythagoreanView.setCathetusLengths(cathetusA, cathetusB);
    }
}
```

---

## **Этап 2: Создание Кастомного View (`PythagoreanView`)**

Это сердце нашего приложения. Стандартные компоненты не умеют рисовать треугольники и анимировать их, поэтому мы создаем свой собственный, наследуя его от класса `View`.

### 2.1. Структура класса

*   **Наследование:** `public class PythagoreanView extends View`.
*   **Конструкторы:** Мы должны реализовать три стандартных конструктора, чтобы View можно было создавать как из кода, так и из XML-макета. Все они вызывают наш внутренний метод `init()`.
*   **`init()`:** Метод для первоначальной настройки. Здесь мы создаем объекты `Paint` — "кисти", которыми будем рисовать. Для каждой фигуры (линии, квадраты) мы создаем свою кисть, задавая ей цвет, стиль (заливка/контур), толщину и т.д.
*   **`onDraw(Canvas canvas)`:** Самый важный метод. Он вызывается системой каждый раз, когда View нужно перерисовать. В качестве аргумента он получает объект `Canvas` — "холст", на котором мы и будем рисовать, используя наши "кисти" (`Paint`).

### 2.2. Рисование фигур

Внутри `onDraw` мы выполняем следующие действия:
1.  **Получаем размеры View:** `getWidth()` и `getHeight()`.
2.  **Вычисляем координаты:** Находим центр области рисования и от него рассчитываем координаты вершин треугольника (`p1x`, `p1y`, `p2x`, `p2y` и т.д.).
3.  **Создаем контуры (`Path`):** Для сложных фигур, таких как треугольники и повернутые квадраты, мы используем `Path`. Мы "перемещаем перо" в начальную точку (`moveTo`), затем "проводим линии" (`lineTo`) и "замыкаем" контур (`close()`).
4.  **Рисуем на холсте:** Вызываем `canvas.drawPath(path, paint)`, чтобы отрисовать созданный контур с помощью выбранной кисти.

### 2.3. Анимация "Переливания"

Анимация — это, по сути, быстрая перерисовка. `ValueAnimator` помогает нам организовать этот процесс.

1.  **`startVisualization()`:** В этом методе мы создаем и запускаем `ValueAnimator`, который за 6 секунд плавно изменяет числовое значение от `0.0f` до `1.0f`.
2.  **`addUpdateListener`:** Мы добавляем слушателя, который будет вызываться на каждом "тике" анимации.
3.  **`animationProgress`:** В слушателе мы получаем текущее значение анимации (от 0 до 1) и сохраняем его в переменную `animationProgress`.
4.  **`invalidate()`:** Самый главный шаг! Мы вызываем `invalidate()`, что заставляет систему снова вызвать метод `onDraw`.
5.  **Применение `animationProgress` в `onDraw`:** В `onDraw` мы используем `animationProgress` для управления прозрачностью (альфа-каналом) наших квадратов:
    *   **Квадраты на катетах:** `squareAPaint.setAlpha((int) (255 * (1 - animationProgress)))`. Их прозрачность меняется от 255 (полностью видимый) до 0 (полностью невидимый).
    *   **Квадрат на гипотенузе:** `squareCPaint.setAlpha((int) (255 * animationProgress))`. Его прозрачность, наоборот, меняется от 0 до 255.

Таким образом, на каждом кадре анимации квадраты A и B становятся чуть-чуть прозрачнее, а квадрат C — чуть-чуть виднее, создавая эффект "перетекания".

### 2.4. Полный код `PythagoreanView.java`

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
    private float animationProgress = 0f; // Переменная для отслеживания прогресса анимации (от 0 до 1)
    private ValueAnimator animator;

    // Храним базовые цвета, чтобы не потерять их при изменении прозрачности
    private final int colorA = 0xFFE57373; // Красный
    private final int colorB = 0xFF64B5F6; // Синий
    private final int colorC = 0xFF81C784; // Зеленый

    // Стандартные конструкторы View
    public PythagoreanView(Context context) { super(context); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs) { super(context, attrs); init(); }
    public PythagoreanView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); init(); }

    // Метод для инициализации "кистей"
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

    // Метод для получения данных из MainActivity
    public void setCathetusLengths(float a, float b) {
        cathetusA = a * 2.5f; // Увеличиваем масштаб для наглядности
        cathetusB = b * 2.5f;
        reset(); // Сбрасываем анимацию и перерисовываем при изменении размеров
    }

    // Метод сброса анимации
    public void reset() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animationProgress = 0f;
        invalidate(); // Запускаем перерисовку, чтобы показать начальное состояние
    }

    // Метод запуска анимации
    public void startVisualization() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000); // Длительность 6 секунд
        animator.setInterpolator(new LinearInterpolator()); // Анимация идет с постоянной скоростью
        animator.addUpdateListener(updatedAnimation -> {
            animationProgress = (float) updatedAnimation.getAnimatedValue();
            invalidate(); // Перерисовываем View на каждом кадре анимации
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas == null) return;

        // Устанавливаем цвета и прозрачность в соответствии с прогрессом анимации
        squareAPaint.setColor(colorA);
        squareBPaint.setColor(colorB);
        squareCPaint.setColor(colorC);

        // Чем больше animationProgress, тем прозрачнее квадраты A и B
        squareAPaint.setAlpha((int) (255 * (1 - animationProgress)));
        squareBPaint.setAlpha((int) (255 * (1 - animationProgress)));
        // Чем больше animationProgress, тем виднее квадрат C
        squareCPaint.setAlpha((int) (255 * animationProgress));

        // --- Геометрия и рисование ---
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        // Вершины треугольника (прямой угол в точке p1)
        float p1x = centerX - cathetusB / 2f;
        float p1y = centerY + cathetusA / 2f;
        float p2x = p1x;
        float p2y = p1y - cathetusA;
        float p3x = p1x + cathetusB;
        float p3y = p1y;

        // Рисуем квадрат A (на катете A)
        Path squareAPath = new Path();
        squareAPath.moveTo(p1x, p1y);
        squareAPath.lineTo(p2x, p2y);
        squareAPath.lineTo(p2x - cathetusA, p2y);
        squareAPath.lineTo(p1x - cathetusA, p1y);
        squareAPath.close();
        canvas.drawPath(squareAPath, squareAPaint); // Заливка
        canvas.drawPath(squareAPath, linePaint);  // Контур

        // Рисуем квадрат B (на катете B)
        Path squareBPath = new Path();
        squareBPath.moveTo(p1x, p1y);
        squareBPath.lineTo(p3x, p3y);
        squareBPath.lineTo(p3x, p3y + cathetusB);
        squareBPath.lineTo(p1x, p1y + cathetusB);
        squareBPath.close();
        canvas.drawPath(squareBPath, squareBPaint);
        canvas.drawPath(squareBPath, linePaint);

        // Рисуем квадрат C (на гипотенузе)
        Path squareCPath = new Path();
        squareCPath.moveTo(p2x, p2y);
        squareCPath.lineTo(p3x, p3y);
        float p4x = p3x + cathetusA; // Это исправленная геометрия для рисования "наружу"
        float p4y = p3y - cathetusB;
        float p5x = p2x + cathetusA;
        float p5y = p2y - cathetusB;
        squareCPath.lineTo(p4x, p4y);
        squareCPath.lineTo(p5x, p5y);
        squareCPath.close();
        canvas.drawPath(squareCPath, squareCPaint);
        canvas.drawPath(squareCPath, linePaint);

        // Рисуем сам треугольник поверх всего, чтобы его было видно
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

## **Заключение**

Мы создали полноценное интерактивное приложение с нуля, пройдя путь от проектирования интерфейса до кастомного рисования и анимации. Этот проект — отличная демонстрация того, как несколько базовых концепций Android SDK могут быть скомбинированы для создания наглядного и полезного образовательного инструмента.

**Возможные пути для дальнейшего развития:**
*   Реализовать "честное" разрезание квадратов на фрагменты (доказательство Перегаля) и анимировать их перемещение.
*   Добавить `EditText` для возможности вводить точные значения длин катетов с клавиатуры.
*   Отображать числовые значения площадей `a²`, `b²` и `c²` и показывать, что `a² + b²` действительно равно `c²`.
*   Улучшить визуальный стиль, добавить тени, градиенты или более сложные анимации.
