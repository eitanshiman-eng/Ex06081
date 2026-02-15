package com.example.ex06081;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText eT;
    Button btn;
    String etStr;
    int etInt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eT = findViewById(R.id.eT);
        btn = findViewById(R.id.btn);
    }

    public void clicked(View view) {
        etStr = eT.getText().toString();

        if (!etStr.isEmpty()) {
            etInt = Integer.parseInt(etStr);

            if (etInt % 7 == 0) {
                btn.setText("BOOM!");
            } else {
                btn.setText(etStr);
            }
            eT.setText("");
        }
    }
}