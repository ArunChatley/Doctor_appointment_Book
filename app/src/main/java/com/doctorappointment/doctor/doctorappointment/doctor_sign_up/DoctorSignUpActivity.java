package com.doctorappointment.doctor.doctorappointment.doctor_sign_up;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.annotation.NonNull;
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
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeActivity;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorSignUpActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorSignUpActivity;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpPojo;
import com.firebase.client.Firebase;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DoctorSignUpActivity extends AppCompatActivity {

    private TextInputEditText reg_doc_name, reg_doc_contact, reg_doc_email,
            reg_qualification, reg_specialze, reg_doc_city, reg_doc_state, reg_doc_password;
    private Button register_doc_btn;
    private TextView alreadyUser_text_doc;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private AwesomeValidation awesomeValidation;
    private String name, contact, email, qualification, specialze, city, state, password;
    private FirebaseDatabase database;
    private DatabaseReference reference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_sign_up);

        reg_doc_name = findViewById(R.id.reg_doc_name);
        reg_doc_contact = findViewById(R.id.reg_doc_contact);
        reg_doc_email = findViewById(R.id.reg_doc_email);
        reg_qualification = findViewById(R.id.reg_qualification);
        reg_specialze = findViewById(R.id.reg_specialze);
        reg_doc_city = findViewById(R.id.reg_doc_city);
        reg_doc_state = findViewById(R.id.reg_doc_state);
        reg_doc_password = findViewById(R.id.reg_doc_password);

        register_doc_btn = findViewById(R.id.register_doc_btn);
        alreadyUser_text_doc = findViewById(R.id.alreadyUser_text_doc);

        progressBar = findViewById(R.id.progressBar);
        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);

        Firebase.setAndroidContext(this);
        database=FirebaseDatabase.getInstance();
        reference=database.getReference("Doctor");
        //Get Firebase auth instance
        auth = FirebaseAuth.getInstance();

        register_doc_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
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

    private void saveData() {
        name = reg_doc_name.getText().toString();
        contact = reg_doc_contact.getText().toString();
        email = reg_doc_email.getText().toString();
        qualification = reg_qualification.getText().toString();
        specialze = reg_specialze.getText().toString();
        city = reg_doc_city.getText().toString();
        state = reg_doc_state.getText().toString();
        password = reg_doc_password.getText().toString();

        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_doc_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_qualification, "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$", R.string.qualification);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_specialze, "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$", R.string.specialze);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_doc_city, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.city_name);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_doc_state, "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$", R.string.state);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_doc_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);
        awesomeValidation.addValidation(DoctorSignUpActivity.this, R.id.reg_doc_contact, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);

        if (awesomeValidation.validate() && !password.isEmpty()) {

            final ProgressDialog dialog=new ProgressDialog(this);
            dialog.setMessage("Loading.........");
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(true);
            dialog.show();
            //create user
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(DoctorSignUpActivity.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
//                            Toast.makeText(DoctorSignUpActivity.this, "createUserWithEmail:onComplete:" + task.isSuccessful(), Toast.LENGTH_SHORT).show();
//                            progressBar.setVisibility(View.GONE);
                            // If sign in fails, display a message to the user. If sign in succeeds
                            // the auth state listener will be notified and logic to handle the
                            // signed in user can be handled in the listener.
                            if (!task.isSuccessful()) {
                                Toast.makeText(DoctorSignUpActivity.this, "Authentication failed." + task.getException(),
                                        Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            } else {

                                DoctorPojoSignUp pojo=new DoctorPojoSignUp(name,contact
                                        ,email,qualification,specialze,city,state,password);
                                String Id=reference.push().getKey();

                                reference.child(Id).setValue(pojo);
    startActivity(new Intent(DoctorSignUpActivity.this, DoctorHomeActivity.class)
    .putExtra("docEmail",email));


                                reg_doc_name.setText("");
                                reg_doc_contact.setText("");
                                reg_doc_email.setText("");
                                reg_qualification.setText("");
                                reg_specialze.setText("");
                                reg_doc_city.setText("");
                                reg_doc_state.setText("");
                                reg_doc_password.setText("");
                                dialog.dismiss();
                                finish();
                            }
                        }
                    });

            Toast.makeText(DoctorSignUpActivity.this, "Registered Sucessfully", Toast.LENGTH_SHORT).show();
        }else if (awesomeValidation.validate() && password.isEmpty()){
            Toast.makeText(this, "Enter a valid password", Toast.LENGTH_SHORT).show();

        }
    }
}
