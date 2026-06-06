package com.example.internship2026;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class calculateex extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculateex);

        EditText e1=findViewById(R.id.e1);
        EditText e2=findViewById(R.id.e2);
        Button b1=findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
                                  @Override
                                  public void onClick(View view) {

                                      int a = Integer.parseInt(e1.getText().toString());
                                      int b = Integer.parseInt(e2.getText().toString());
                                      int ans = a + b;
                                      Toast.makeText(calculateex.this, "Addition is:" + ans, Toast.LENGTH_SHORT).show();
                                  }
                              });

            Button b2=findViewById(R.id.b2);
             b2.setOnClickListener(new View.OnClickListener() {
                                       @Override
                                       public void onClick(View view) {

                                           int a = Integer.parseInt(e1.getText().toString());
                                           int b = Integer.parseInt(e2.getText().toString());
                                           int ans1 = a - b;
                                           Toast.makeText(calculateex.this, "Substraction is:" + ans1, Toast.LENGTH_SHORT).show();
                                       }
                                   });

                Button b3=findViewById(R.id.b3);
                b3.setOnClickListener(new View.OnClickListener() {
                                          @Override
                                          public void onClick(View view) {

                                              int a = Integer.parseInt(e1.getText().toString());
                                              int b = Integer.parseInt(e2.getText().toString());
                                              int ans2 = a * b;
                                              Toast.makeText(calculateex.this, "Multiplication is:" + ans2, Toast.LENGTH_SHORT).show();
                                          }
                                      });

                    Button b4=findViewById(R.id.b4);
                    b4.setOnClickListener(new View.OnClickListener()

                 {
                     @Override
                     public void onClick (View view){

                     int a = Integer.parseInt(e1.getText().toString());
                     int b = Integer.parseInt(e2.getText().toString());
                     int ans3 = a / b;
                     Toast.makeText(calculateex.this, "Divition is:" + ans3, Toast.LENGTH_SHORT).show();
                 }
                 });


    }
}