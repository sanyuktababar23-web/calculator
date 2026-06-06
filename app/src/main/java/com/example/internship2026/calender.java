package com.example.internship2026;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class calender extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calender);

        DatePicker d1=findViewById(R.id.d1);
        Button b1=findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int a = d1.getYear();
                int b = (d1.getMonth()+1);
                int  c =d1.getDayOfMonth();
                String d = a + "/" + b + "/" + c;
                Toast.makeText(calender.this,d, Toast.LENGTH_SHORT).show();



            }
        });
    }
}