package com.example.hellotoast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private int mCount = 0;
    private TextView mShowCount;
    private Button mButtonZero;
    private Button mButtonCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط العناصر البرمجية بالعناصر الموجودة في التصميم (XML)
        mShowCount = findViewById(R.id.show_count);
        mButtonZero = findViewById(R.id.button_zero);
        mButtonCount = findViewById(R.id.button_count);
    }

    // دالة زر Toast
    public void showToast(View view) {
        Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show();
    }

    // دالة زر Count (تغيير الألوان والزيادة)
    public void countUp(View view) {
        mCount++;
        if (mShowCount != null) {
            mShowCount.setText(Integer.toString(mCount));
        }

        mButtonZero.setBackgroundColor(ContextCompat.getColor(this, R.color.magenta));

        if (mCount % 2 == 0) {
            view.setBackgroundColor(ContextCompat.getColor(this, R.color.blue)); // زوجي -> أزرق
        } else {
            view.setBackgroundColor(ContextCompat.getColor(this, R.color.green)); // فردي -> أخضر
        }
    }

    public void showZero(View view) {
        mCount = 0;
        mShowCount.setText(String.valueOf(mCount));


        view.setBackgroundColor(ContextCompat.getColor(this, R.color.gray));


        mButtonCount.setBackgroundColor(ContextCompat.getColor(this, R.color.purple_500));
    }
}