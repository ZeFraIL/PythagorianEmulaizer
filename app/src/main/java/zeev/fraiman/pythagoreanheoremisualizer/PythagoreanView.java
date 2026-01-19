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
    private float animationProgress = 0f;
    private ValueAnimator animator;

    // Store base colors to prevent issues during animation
    private final int colorA = 0xFFE57373; // Red 300
    private final int colorB = 0xFF64B5F6; // Blue 300
    private final int colorC = 0xFF81C784; // Green 300

    public PythagoreanView(Context context) {
        super(context);
        init();
    }

    public PythagoreanView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public PythagoreanView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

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

    public void setCathetusLengths(float a, float b) {
        cathetusA = a * 2.5f;
        cathetusB = b * 2.5f;
        reset(); // Reset animation and redraw
    }

    public void reset() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animationProgress = 0f;
        invalidate();
    }

    public void startVisualization() {
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(6000); // Changed to 6 seconds
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(updatedAnimation -> {
            animationProgress = (float) updatedAnimation.getAnimatedValue();
            invalidate();
        });
        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas == null) return;

        // Set alpha based on animation progress
        squareAPaint.setColor(colorA);
        squareBPaint.setColor(colorB);
        squareCPaint.setColor(colorC);

        squareAPaint.setAlpha((int) (255 * (1 - animationProgress)));
        squareBPaint.setAlpha((int) (255 * (1 - animationProgress)));
        squareCPaint.setAlpha((int) (255 * animationProgress));

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        // Triangle vertices (right angle at p1)
        float p1x = centerX - cathetusB / 2f;
        float p1y = centerY + cathetusA / 2f;
        float p2x = p1x;
        float p2y = p1y - cathetusA;
        float p3x = p1x + cathetusB;
        float p3y = p1y;

        // Draw Square A
        Path squareAPath = new Path();
        squareAPath.moveTo(p1x, p1y);
        squareAPath.lineTo(p2x, p2y);
        squareAPath.lineTo(p2x - cathetusA, p2y);
        squareAPath.lineTo(p1x - cathetusA, p1y);
        squareAPath.close();
        canvas.drawPath(squareAPath, squareAPaint);
        canvas.drawPath(squareAPath, linePaint);

        // Draw Square B
        Path squareBPath = new Path();
        squareBPath.moveTo(p1x, p1y);
        squareBPath.lineTo(p3x, p3y);
        squareBPath.lineTo(p3x, p3y + cathetusB);
        squareBPath.lineTo(p1x, p1y + cathetusB);
        squareBPath.close();
        canvas.drawPath(squareBPath, squareBPaint);
        canvas.drawPath(squareBPath, linePaint);

        // Draw Square C
        Path squareCPath = new Path();
        squareCPath.moveTo(p2x, p2y);
        squareCPath.lineTo(p3x, p3y);
        float p4x = p3x + cathetusA;
        float p4y = p3y - cathetusB;
        float p5x = p2x + cathetusA;
        float p5y = p2y - cathetusB;
        squareCPath.lineTo(p4x, p4y);
        squareCPath.lineTo(p5x, p5y);
        squareCPath.close();
        canvas.drawPath(squareCPath, squareCPaint);
        canvas.drawPath(squareCPath, linePaint);

        // Draw the triangle on top
        Path trianglePath = new Path();
        trianglePath.moveTo(p1x, p1y);
        trianglePath.lineTo(p2x, p2y);
        trianglePath.lineTo(p3x, p3y);
        trianglePath.close();
        canvas.drawPath(trianglePath, linePaint);
    }
}
