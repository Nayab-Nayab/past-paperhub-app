package com.example.madproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

    public class LoginActivity extends AppCompatActivity {

        EditText edtUsername, edtPassword;
        Button btnLogin;

        // Hardcoded credentials for now
        private final String ADMIN_USER = "admin";
        private final String ADMIN_PASS = "admin123";

        private final String STUDENT_USER = "student";
        private final String STUDENT_PASS = "student123";

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_login); // your login.xml

            edtUsername = findViewById(R.id.edtUsername);
            edtPassword = findViewById(R.id.edtPassword);
            btnLogin = findViewById(R.id.btnLogin);

            btnLogin.setOnClickListener(v -> {
                String user = edtUsername.getText().toString().trim();
                String pass = edtPassword.getText().toString().trim();

                if (user.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Enter username and password", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Admin login
                if (user.equals(ADMIN_USER) && pass.equals(ADMIN_PASS)) {
                    Toast.makeText(LoginActivity.this, "Welcome Admin!", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(LoginActivity.this, SubjectActivity.class);
                    i.putExtra("isAdmin", true);
                    startActivity(i);
                    finish();
                }
                // Student login
                else if (user.equals(STUDENT_USER) && pass.equals(STUDENT_PASS)) {
                    Toast.makeText(LoginActivity.this, "Welcome Student!", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(LoginActivity.this, SubjectActivity.class);
                    i.putExtra("isAdmin", false);
                    startActivity(i);
                    finish();
                }
                else {
                    Toast.makeText(LoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
            });
        }
    };


