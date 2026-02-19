package ctr.alt.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ctr.alt.gymapp.fragments.HomeFragment;

public class SignInActivity extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        ConstraintLayout rootLayout = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout, (view, insets) -> {
            Insets imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime());
            Insets systemBarsInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(
                    view.getPaddingLeft(),
                    view.getPaddingTop(),
                    view.getPaddingRight(),
                    imeInsets.bottom > 0 ? imeInsets.bottom : systemBarsInsets.bottom
            );
            return insets;
        });
        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        login = findViewById(R.id.loginButton);

        login.setOnClickListener(v -> {
           String emailValue = email.getText().toString().trim();
           String passwordValue = password.getText().toString().trim();

           if(!emailValue.isEmpty() && !passwordValue.isEmpty()) {
               Intent intent = new Intent(SignInActivity.this, HomeActivity.class);
        //       Intent mainActivity = new Intent(SignInActivity.this, MainActivity.class);

               startActivity(intent);
           //    startActivity(mainActivity);
               finish();
           } else {
               Toast.makeText(this, "Enter the correct details", Toast.LENGTH_SHORT).show();
           }
        });
    }
}