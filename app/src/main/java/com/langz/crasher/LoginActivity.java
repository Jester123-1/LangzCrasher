package com.langz.crasher;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvInfo;
    private SenderPrefs prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Ini yang manggil XML lo

        prefs = new SenderPrefs(this);
        
        // Pastiin ID ini SAMA PERSIS sama yang ada di activity_login.xml
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvInfo = findViewById(R.id.tvInfo);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = etUsername.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();

                if (user.isEmpty() || pass.isEmpty()) {
                    tvInfo.setTextColor(0xFFFF0000);
                    tvInfo.setText("Username dan password kosong, Tuan!");
                    return;
                }

                // Cek akun owner
                if (user.equals("langz") && pass.equals("LANGZ7")) {
                    prefs.setMode(SenderPrefs.MODE_GLOBAL);
                    prefs.setOwner(true);
                    prefs.setUsername(user);
                    
                    Intent i = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(i);
                    finish(); 
                    return;
                }

                // Cek akun user biasa
                if (user.equals("user") && pass.equals("user123")) {
                    prefs.setMode(SenderPrefs.MODE_PRIVATE);
                    prefs.setOwner(false);
                    prefs.setUsername(user);
                    
                    Intent i = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(i);
                    finish();
                    return;
                }

                tvInfo.setTextColor(0xFFFF0000);
                tvInfo.setText("Username atau password salah, anjir!");
            }
        });
    }
                    }
