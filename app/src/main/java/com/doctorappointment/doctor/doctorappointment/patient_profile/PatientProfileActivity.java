package com.doctorappointment.doctor.doctorappointment.patient_profile;

import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;
import de.hdodenhof.circleimageview.CircleImageView;

public class PatientProfileActivity extends AppCompatActivity {

    private TextView text_patient_name,textView_patient_email,textView_patient_Mobile,
            text_patient_age,textView_city,textView_patient_State;
    private CircleImageView imageView_patient;
    private Button button_patient_back;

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
