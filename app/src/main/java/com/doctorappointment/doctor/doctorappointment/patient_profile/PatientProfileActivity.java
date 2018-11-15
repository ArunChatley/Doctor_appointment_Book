package com.doctorappointment.doctor.doctorappointment.patient_profile;

import android.support.annotation.NonNull;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorPojoSignUp;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpPojo;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import de.hdodenhof.circleimageview.CircleImageView;

public class PatientProfileActivity extends AppCompatActivity {

    private TextView text_patient_name,textView_patient_email,textView_patient_Mobile,
            text_patient_age,textView_city,textView_patient_State;
    private CircleImageView imageView_patient;
    private Button button_patient_back;

    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_profile);

        imageView_patient=findViewById(R.id.imageView_patient);

        text_patient_name=findViewById(R.id.text_patient_name);
        textView_patient_email=findViewById(R.id.textView_patient_email);
        textView_patient_Mobile=findViewById(R.id.textView_patient_Mobile);
        text_patient_age=findViewById(R.id.text_patient_age);
        textView_city=findViewById(R.id.textView_city);
        textView_patient_State=findViewById(R.id.textView_patient_State);





        button_patient_back=findViewById(R.id.button_patient_back);

        Toolbar toolbar = findViewById(R.id.toolbar_patient_profile);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Patient Profile");


        reference = FirebaseDatabase.getInstance().getReference("User");

        Bundle bundle = getIntent().getExtras();
        final String email = bundle.getString("docMail");

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    PatientSignUpPojo pojoSignUp =postSnapshot.getValue(PatientSignUpPojo.class);

                    if (pojoSignUp.getEmail().equals(email)) {

                        text_patient_name.setText(pojoSignUp.getUserName());
                        textView_patient_email.setText(pojoSignUp.getEmail());
                        textView_patient_Mobile.setText(pojoSignUp.getContact());
                        text_patient_age.setText(pojoSignUp.getAge());
                        textView_city.setText(pojoSignUp.getCity());
                        textView_patient_State.setText(pojoSignUp.getState());

                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
