package com.doctorappointment.doctor.doctorappointment.patient_sign_up;

import android.content.Intent;
import android.support.design.widget.TextInputEditText;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;

public class PatientSignUpActivity extends AppCompatActivity {

    private TextInputEditText reg_user_name,reg_contact_no,reg_email,
            reg_age,reg_city,reg_state,registration_password;
    private TextView alreadyUser_textView;
    private Button register_btn;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        reg_user_name=findViewById(R.id.reg_user_name);
        reg_contact_no=findViewById(R.id.reg_contact_no);
        reg_email=findViewById(R.id.reg_email);
        reg_age=findViewById(R.id.reg_age);
        reg_city=findViewById(R.id.reg_city);
        reg_state=findViewById(R.id.reg_state);
        registration_password=findViewById(R.id.registration_password);

        register_btn=findViewById(R.id.register_btn);

        alreadyUser_textView=findViewById(R.id.alreadyUser_textView);

        progressBar=findViewById(R.id.progressBar);


        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(PatientSignUpActivity.this, "Registered Sucessfully", Toast.LENGTH_SHORT).show();
            }
        });

        alreadyUser_textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(PatientSignUpActivity.this, LoginActivity.class));
                finish();

            }
        });

    }
}
