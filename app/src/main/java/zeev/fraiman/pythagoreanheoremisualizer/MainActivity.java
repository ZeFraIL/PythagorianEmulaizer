package zeev.fraiman.pythagoreanheoremisualizer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final int INITIAL_PROGRESS = 50;

    private SeekBar seekbarA, seekbarB;
    private TextView valueA, valueB;
    private Button visualizeButton, resetButton;
    private PythagoreanView pythagoreanView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        seekbarA = findViewById(R.id.seekbar_a);
        seekbarB = findViewById(R.id.seekbar_b);
        valueA = findViewById(R.id.value_a);
        valueB = findViewById(R.id.value_b);
        visualizeButton = findViewById(R.id.visualize_button);
        resetButton = findViewById(R.id.reset_button);
        pythagoreanView = findViewById(R.id.pythagorean_view);

        // Set initial state
        resetToInitialState();

        setupSeekBarListeners();
        setupButtonListeners();
    }

    private void setupSeekBarListeners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    if (seekBar.getId() == R.id.seekbar_a) {
                        valueA.setText(String.valueOf(progress));
                    } else if (seekBar.getId() == R.id.seekbar_b) {
                        valueB.setText(String.valueOf(progress));
                    }
                    updatePythagoreanView();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Not needed for now
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Not needed for now
            }
        };

        seekbarA.setOnSeekBarChangeListener(listener);
        seekbarB.setOnSeekBarChangeListener(listener);
    }

    private void setupButtonListeners() {
        visualizeButton.setOnClickListener(v -> pythagoreanView.startVisualization());
        resetButton.setOnClickListener(v -> resetToInitialState());
    }

    private void resetToInitialState() {
        // Reset seekbars to their initial state
        seekbarA.setProgress(INITIAL_PROGRESS);
        seekbarB.setProgress(INITIAL_PROGRESS);

        // Update text views
        valueA.setText(String.valueOf(INITIAL_PROGRESS));
        valueB.setText(String.valueOf(INITIAL_PROGRESS));

        // Update the custom view (this also resets the animation)
        updatePythagoreanView();
    }

    private void updatePythagoreanView() {
        float cathetusA = seekbarA.getProgress();
        float cathetusB = seekbarB.getProgress();
        pythagoreanView.setCathetusLengths(cathetusA, cathetusB);
    }
}