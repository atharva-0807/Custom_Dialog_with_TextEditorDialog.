package com.example.dialoogtask;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
        implements DialogBox.TextListener {

    EditText edt1;
    TextView txtresult;
    Button btn1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edt1 = findViewById(R.id.edt1);
        txtresult = findViewById(R.id.txtresult);
        btn1 = findViewById(R.id.btn1);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text = edt1.getText().toString();

                DialogBox dialogBox =
                        new DialogBox(
                                MainActivity.this,
                                text,
                                MainActivity.this);

                dialogBox.show();
            }
        });
    }

    @Override
    public void onTextEdited(String editedText) {
        txtresult.setText(editedText);
    }
}