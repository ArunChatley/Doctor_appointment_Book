package com.doctorappointment.doctor.doctorappointment.login_page;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;
import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorSignUpActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class LoginActivity extends AppCompatActivity {

    private TextView login_password, login_email, signup_textView;
    private Button login_btn;
    private RadioGroup radio_group;
    private RadioButton radio_doctor, radio_patient;
    private View view;
    private int id;
    private String email_str, password_str;
    private AwesomeValidation awesomeValidation;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        radio_group = findViewById(R.id.radio_group);
        radio_doctor = findViewById(R.id.radio_doctor);
        radio_patient = findViewById(R.id.radio_patient);

        login_password = findViewById(R.id.login_password);
        login_email = findViewById(R.id.login_email);
        login_btn = findViewById(R.id.login_btn);
        signup_textView = findViewById(R.id.signup_textView);
        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);


        //Get Firebase auth instance
        auth = FirebaseAuth.getInstance();

//        if (auth.getCurrentUser() != null) {
////            startActivity(new Intent(LoginActivity.this, DoctorSignUpActivity.class));
////            finish();
//        }

        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginData();

            }
        });



        signup_textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (radio_doctor.isChecked()) {
                    startActivity(new Intent(LoginActivity.this, DoctorSignUpActivity.class));
                    finish();
                } else if (radio_patient.isChecked()) {
                    startActivity(new Intent(LoginActivity.this, PatientSignUpActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Please Select Are You are SignUP As Doctor or Pateint", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    private void loginData() {
        if (radio_doctor.isChecked()) {

            email_str = login_email.getText().toString();
            password_str = login_password.getText().toString();

            awesomeValidation.addValidation(LoginActivity.this, R.id.login_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);

            if (awesomeValidation.validate() && !password_str.isEmpty()) {

               final ProgressDialog dialog=new ProgressDialog(this);
               dialog.setMessage("Loading.........");
                dialog.setCancelable(false);
                dialog.setCanceledOnTouchOutside(true);
                dialog.show();

//authenticate user
                auth.signInWithEmailAndPassword(email_str, password_str)
                        .addOnCompleteListener(LoginActivity.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                // If sign in fails, display a message to the user. If sign in succeeds
                                // the auth state listener will be notified and logic to handle the
                                // signed in user can be handled in the listener.
//                                progressBar.setVisibility(View.GONE);
                                if (!task.isSuccessful()) {
                                    // there was an error
                                    if (password_str.length() < 6) {
                                        Toast.makeText(LoginActivity.this, "minimum password length 6 characters", Toast.LENGTH_SHORT).show();

                                        dialog.dismiss();
                                    } else {
                                        Toast.makeText(LoginActivity.this, "Authentication failed Incorrect Details", Toast.LENGTH_SHORT).show();

                                        dialog.dismiss();                                    }
                                } else {


                                    startActivity(new Intent(LoginActivity.this, DoctorHomeActivity.class)
                                            .putExtra("docEmail", email_str));
                                    login_email.setText("");
                                    login_password.setText("");
                                    dialog.dismiss();
                                    finish();
                                }
                            }
                        });
            } else if (awesomeValidation.validate() && password_str.isEmpty()) {
                Toast.makeText(this, "Enter a valid password", Toast.LENGTH_SHORT).show();
            }

        } else if (radio_patient.isChecked()) {

            email_str = login_email.getText().toString();
            password_str = login_password.getText().toString();

            awesomeValidation.addValidation(LoginActivity.this, R.id.login_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);

            if (awesomeValidation.validate() && !password_str.isEmpty()) {

                final ProgressDialog dialog=new ProgressDialog(this);
                dialog.setMessage("Loading.........");
                dialog.setCancelable(false);
                dialog.setCanceledOnTouchOutside(true);
                dialog.show();

//authenticate user
                auth.signInWithEmailAndPassword(email_str, password_str)
                        .addOnCompleteListener(LoginActivity.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                // If sign in fails, display a message to the user. If sign in succeeds
                                // the auth state listener will be notified and logic to handle the
                                // signed in user can be handled in the listener.
//                                progressBar.setVisibility(View.GONE);
                                if (!task.isSuccessful()) {
                                    // there was an error
                                    if (password_str.length() < 6) {
                                        Toast.makeText(LoginActivity.this, "minimum password length 6 characters", Toast.LENGTH_SHORT).show();
                                        dialog.dismiss();
                                    } else {
                                        Toast.makeText(LoginActivity.this, "Authentication failed Incorrect Details", Toast.LENGTH_SHORT).show();
                                        dialog.dismiss();
                                    }
                                } else {
                                    startActivity(new Intent(LoginActivity.this, PatientHomeActivity.class).
                                            putExtra("docEmail", email_str));
                                    dialog.dismiss();
                                    login_email.setText("");
                                    login_password.setText("");
                                    finish();
                                }
                            }
                        });

            } else if (awesomeValidation.validate() && password_str.isEmpty()) {
                Toast.makeText(this, "Enter a valid password", Toast.LENGTH_SHORT).show();

            }
        } else {
            Toast.makeText(LoginActivity.this, "Please Select Are You Login As Doctor or Pateint", Toast.LENGTH_SHORT).show();
        }

    }
}
