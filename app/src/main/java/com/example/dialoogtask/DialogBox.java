package com.example.dialoogtask;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class DialogBox extends Dialog {

    RadioButton radiobtnupper;
    RadioButton radiobtnlower;
    RadioButton radiobtnreverse;
    RadioButton radiobtninitcap;

    Button btnsubmit;
    TextView txtdialog;

    String text;
    TextListener listener;

    public interface TextListener {
        void onTextEdited(String editedText);
    }

    public DialogBox(@NonNull Context context,
                     String text,
                     TextListener listener) {
        super(context);

        this.text = text;
        this.listener = listener;

        setContentView(R.layout.dialog_box);

        initViews();
        setUpListener();
    }

    public void initViews() {

        radiobtnupper = findViewById(R.id.radiobtnupper);
        radiobtnlower = findViewById(R.id.radiobtnlower);
        radiobtnreverse = findViewById(R.id.radiobtnreverse);
        radiobtninitcap = findViewById(R.id.radiobtninitcap);

        txtdialog = findViewById(R.id.txtdialog);

        btnsubmit = findViewById(R.id.btnsubmit);

        txtdialog.setText(text);
    }

    public void setUpListener() {

        radiobtnupper.setOnClickListener(new Myupper());
        radiobtnlower.setOnClickListener(new Mylower());
        radiobtnreverse.setOnClickListener(new Myreverse());
        radiobtninitcap.setOnClickListener(new Myinit());

        btnsubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                listener.onTextEdited(
                        txtdialog.getText().toString());

                dismiss();
            }
        });
    }

    class Myupper implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            txtdialog.setText(
                    txtdialog.getText().toString().toUpperCase());
        }
    }

    class Mylower implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            txtdialog.setText(
                    txtdialog.getText().toString().toLowerCase());
        }
    }

    class Myreverse implements View.OnClickListener {
        @Override
        public void onClick(View v) {

            String reversed =
                    new StringBuilder(
                            txtdialog.getText().toString())
                            .reverse()
                            .toString();

            txtdialog.setText(reversed);
        }
    }

    class Myinit implements View.OnClickListener {
        @Override
        public void onClick(View v) {

            String str = txtdialog.getText().toString();

            String words[] = str.split(" ");

            String result = "";

            for (String word : words) {

                if (word.length() > 0) {

                    result += Character.toUpperCase(word.charAt(0))
                            + word.substring(1).toLowerCase()
                            + " ";
                }
            }

            txtdialog.setText(result.trim());
        }
    }
}