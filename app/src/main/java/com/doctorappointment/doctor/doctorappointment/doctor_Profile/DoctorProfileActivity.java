package com.doctorappointment.doctor.doctorappointment.doctor_Profile;

import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorProfileActivity extends AppCompatActivity {

    private TextView text_doctor_name,textView_doctor_email,textView_doctor_Mobile,
            text_doctor_quaification,textView_Specialize,textView_doctor_State;
    private CircleImageView imageView_doctor;
    private Button button_doctor_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_profile);

        imageView_doctor=findViewById(R.id.imageView_doctor);

        text_doctor_name=findViewById(R.id.text_doctor_name);
        textView_doctor_email=findViewById(R.id.textView_doctor_email);
        textView_doctor_Mobile=findViewById(R.id.textView_doctor_Mobile);
        text_doctor_quaification=findViewById(R.id.text_doctor_quaification);
        textView_Specialize=findViewById(R.id.textView_Specialize);
        textView_doctor_State=findViewById(R.id.textView_doctor_State);

        button_doctor_back=findViewById(R.id.button_doctor_back);


        Toolbar toolbar = findViewById(R.id.toolbar_doctor_profile);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Doctor Profile");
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
