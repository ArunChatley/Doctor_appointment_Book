package com.doctorappointment.doctor.doctorappointment.login_page;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.sign_up.SignUpActivity;

public class LoginActivity extends AppCompatActivity {

    private TextView login_password, login_email, signup_textView;
    private Button login_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        login_password = findViewById(R.id.login_password);
        login_email = findViewById(R.id.login_email);
        login_btn = findViewById(R.id.login_btn);
        signup_textView = findViewById(R.id.signup_textView);


        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, PatientHomeActivity.class));
                finish();
            }
        });

        signup_textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, SignUpActivity.class));
                finish();

            }
        });

    }
}
