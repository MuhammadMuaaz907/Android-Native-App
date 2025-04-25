package com.example.demoapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    TextView regBtn;
    TextInputEditText emailTxt, passwordTxt;
    MaterialButton loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        regBtn = this.findViewById(R.id.reg_btn);
        emailTxt = this.findViewById(R.id.email);
        passwordTxt = this.findViewById(R.id.password);
        loginBtn = this.findViewById(R.id.login_btn);

        loginBtn.setOnClickListener(v -> {
            validateLogin();
        });

        regBtn.setOnClickListener(v -> {

            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);
        });

    }

    public void validateLogin() {
        if (emailTxt.getText().toString().isEmpty()){
            Toast.makeText(this, "Email is Required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(emailTxt.getText().toString()).matches()){
            Toast.makeText(this, "Email must be valid!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (passwordTxt.getText().toString().isEmpty()) {
            Toast.makeText(this, "Password is Required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (passwordTxt.getText().toString().length() < 8) {
            Toast.makeText(this, "Password Should contain atleast 8 Characters!", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Success!", Toast.LENGTH_SHORT).show();
    }
}