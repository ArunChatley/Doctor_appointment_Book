package com.doctorappointment.doctor.doctorappointment.patient_sign_up;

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
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.firebase.client.Firebase;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class PatientSignUpActivity extends AppCompatActivity {

    private TextInputEditText reg_user_name, reg_contact_no, reg_email,
            reg_age, reg_city, reg_state, registration_password;
    private TextView alreadyUser_textView;
    private Button register_btn;
    private ProgressBar progressBar;
    private AwesomeValidation awesomeValidation;
    private String userName, contact, email, age, city, state, password;
    private FirebaseAuth auth;
    private FirebaseDatabase database;
    private DatabaseReference reference;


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
        register_btn = findViewById(R.id.register_btn);
        alreadyUser_textView = findViewById(R.id.alreadyUser_textView);
        progressBar = findViewById(R.id.progressBar);

        Firebase.setAndroidContext(this);

        database = FirebaseDatabase.getInstance();
        reference = database.getReference("User");

        //Get Firebase auth instance
        auth = FirebaseAuth.getInstance();

        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);

//        mref=new FirebaseDatabase()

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

        userName = reg_user_name.getText().toString().trim();
        contact = reg_contact_no.getText().toString().trim();
        email = reg_email.getText().toString().trim();
        age = reg_age.getText().toString().trim();
        city = reg_city.getText().toString().trim();
        state = reg_state.getText().toString().trim();
        password = registration_password.getText().toString().trim();


        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_user_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_city, "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$", R.string.city_name);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_state, "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$", R.string.state);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);
        awesomeValidation.addValidation(PatientSignUpActivity.this, R.id.reg_contact_no, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);

        if (awesomeValidation.validate() && !password.isEmpty()) {

            final ProgressDialog dialog = new ProgressDialog(this);
            dialog.setMessage("Loading.........");
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(true);
            dialog.show();

            //create user
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(PatientSignUpActivity.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
//                            Toast.makeText(PatientSignUpActivity.this, "createUserWithEmail:onComplete:" + task.isSuccessful(), Toast.LENGTH_SHORT).show();
//                            progressBar.setVisibility(View.GONE);
                            // If sign in fails, display a message to the user. If sign in succeeds
                            // the auth state listener will be notified and logic to handle the
                            // signed in user can be handled in the listener.
                            if (!task.isSuccessful()) {
                                Toast.makeText(PatientSignUpActivity.this, "Authentication failed." + task.getException(),
                                        Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            } else {

                                PatientSignUpPojo pojo = new PatientSignUpPojo(userName, contact
                                        , email, age, city, state, password);
                                String Id = reference.push().getKey();

                                reference.child(Id).setValue(pojo);

                                startActivity(new Intent(PatientSignUpActivity.this, PatientHomeActivity.class)
                                        .putExtra("docEmail", email));

                                reg_user_name.setText("");
                                reg_contact_no.setText("");
                                reg_email.setText("");
                                reg_age.setText("");
                                reg_city.setText("");
                                reg_state.setText("");
                                registration_password.setText("");
                                dialog.dismiss();

                                finish();
                            }
                        }
                    });

            Toast.makeText(PatientSignUpActivity.this, "Registered Sucessfully", Toast.LENGTH_SHORT).show();
        } else if (awesomeValidation.validate() && password.isEmpty()) {
            Toast.makeText(this, "Enter a valid password", Toast.LENGTH_SHORT).show();

        }
    }
}
