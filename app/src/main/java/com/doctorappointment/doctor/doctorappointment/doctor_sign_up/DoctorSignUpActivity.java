package com.doctorappointment.doctor.doctorappointment.doctor_sign_up;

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

public class DoctorSignUpActivity extends AppCompatActivity {

    private TextInputEditText reg_doc_name,reg_doc_contact,reg_doc_email,
            reg_qualification,reg_specialze,reg_doc_city,reg_doc_state,reg_doc_password;
    private Button register_doc_btn;
    private TextView alreadyUser_text_doc;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_sign_up);

        reg_doc_name=findViewById(R.id.reg_doc_name);
        reg_doc_contact=findViewById(R.id.reg_doc_contact);
        reg_doc_email=findViewById(R.id.reg_doc_email);
        reg_qualification=findViewById(R.id.reg_qualification);
        reg_specialze=findViewById(R.id.reg_specialze);
        reg_doc_city=findViewById(R.id.reg_doc_city);
        reg_doc_state=findViewById(R.id.reg_doc_state);
        reg_doc_password=findViewById(R.id.reg_doc_password);

        register_doc_btn=findViewById(R.id.register_doc_btn);

        alreadyUser_text_doc=findViewById(R.id.alreadyUser_text_doc);

        progressBar=findViewById(R.id.progressBar);


        register_doc_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(DoctorSignUpActivity.this, "Registered Sucessfully", Toast.LENGTH_SHORT).show();
            }
        });

        alreadyUser_text_doc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(DoctorSignUpActivity.this, LoginActivity.class));
                finish();
            }
        });

    }
}
