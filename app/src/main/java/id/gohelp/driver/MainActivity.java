package id.gohelp.driver;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCalorieTarget;
    private AppCompatButton btnSplit, btnCopy, btnShare, btnReset;
    private CardView resultCardMealSplit;
    private TextView textCalorieSplit;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCalorieTarget = findViewById(R.id.editTextCalorieTarget);
        btnSplit = findViewById(R.id.btnSplit);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCardMealSplit = findViewById(R.id.resultCardMealSplit);
        textCalorieSplit = findViewById(R.id.textCalorieSplit);

        btnSplit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                splitCalories();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void splitCalories() {
        String calorieStr = editTextCalorieTarget.getText().toString().trim();

        if (calorieStr.isEmpty()) {
            Toast.makeText(this, "Please enter a calorie target.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int totalCalories = Integer.parseInt(calorieStr);
            if (totalCalories <= 0) {
                Toast.makeText(this, "Calorie target must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }
            // Standard ratio: 25% breakfast, 35% lunch, 40% dinner
            int breakfast = (int) Math.round(totalCalories * 0.25);
            int lunch = (int) Math.round(totalCalories * 0.35);
            int dinner = totalCalories - (breakfast + lunch); // ensure sum is exact

            resultText = String.format("Breakfast: %d kcal\nLunch: %d kcal\nDinner: %d kcal", breakfast, lunch, dinner);
            textCalorieSplit.setText(resultText);

            resultCardMealSplit.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

            editTextCalorieTarget.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (!resultText.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("MealSplit Result", resultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (!resultText.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
            startActivity(Intent.createChooser(shareIntent, "Share Result"));
        }
    }

    private void resetFields() {
        editTextCalorieTarget.setText("");
        resultText = "";
        textCalorieSplit.setText("Calories per meal will appear here.");
        resultCardMealSplit.setVisibility(View.GONE);
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}