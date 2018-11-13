package com.doctorappointment.doctor.doctorappointment.patient_sign_up;

import android.content.Intent;
import android.support.design.widget.TextInputEditText;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;
import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;

public class PatientSignUpActivity extends AppCompatActivity {

    private TextInputEditText reg_user_name, reg_contact_no, reg_email,
            reg_age, reg_city, reg_state, registration_password;
    private TextView alreadyUser_textView;
    private Button register_btn;
    private ProgressBar progressBar;
    private AwesomeValidation awesomeValidation;
    private String userName, contact, email, age, city, state, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        reg_user_name = findViewById(R.id.reg_user_name);
        reg_contact_no = findViewById(R.id.reg_contact_no);
        reg_email = findViewById(R.id.reg_email);
        reg_age = findViewById(R.id.reg_age);
        reg_city = findViewById(R.id.reg_city);
        reg_state = findViewById(R.id.reg_state);
        registration_password = findViewById(R.id.registration_password);




        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);

        register_btn = findViewById(R.id.register_btn);

        alreadyUser_textView = findViewById(R.id.alreadyUser_textView);

        progressBar = findViewById(R.id.progressBar);


        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();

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

    private void saveData() {

        userName = reg_user_name.getText().toString();
        contact = reg_contact_no.getText().toString();
        email = reg_email.getText().toString();
        age = reg_age.getText().toString();
        city = reg_city.getText().toString();
        state = reg_state.getText().toString();
        password = registration_password.getText().toString();


        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_user_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_city, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.city_name);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_state, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.state);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_contact_no, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);


        if (awesomeValidation.validate()) {

            Toast.makeText(PatientSignUpActivity.this, "Registered Sucessfully", Toast.LENGTH_SHORT).show();


        }
    }
}
