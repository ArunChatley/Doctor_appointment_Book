package com.doctorappointment.doctor.doctorappointment.patient_appointment;

import android.support.annotation.NonNull;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.LinearLayout;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_history.DoctorHistoryActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_history.DoctorHistoryAdapter;
import com.doctorappointment.doctor.doctorappointment.doctor_history.DoctorHistoryModel;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorPojoSignUp;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpPojo;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class PatientAppointmentActivity extends AppCompatActivity {

    private RecyclerView appointment_recycle_view;
    private ArrayList<AppointmentModel> modelArrayList = new ArrayList<AppointmentModel>();
    private FirebaseDatabase database;
    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_appointment);

        Toolbar toolbar = findViewById(R.id.toolbar_patient_appointment);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Book Appointment");

        appointment_recycle_view = findViewById(R.id.appointment_recycle_view);

        database = FirebaseDatabase.getInstance();
        reference = database.getReference("Doctor");

        MyAppointmentList();

//        AppointmentAdapter appointmentAdapter=new AppointmentAdapter(MyAppointmentList(),PatientAppointmentActivity.this);
//        appointment_recycle_view.setLayoutManager(new LinearLayoutManager(PatientAppointmentActivity.this,
//                LinearLayout.VERTICAL, false));
//        appointment_recycle_view.setAdapter(appointmentAdapter);

    }

    private void MyAppointmentList() {

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {

                    DoctorPojoSignUp pojo = postSnapshot.getValue(DoctorPojoSignUp.class);

                    AppointmentModel model = new AppointmentModel(pojo.getName(),
                            pojo.getQualification(), pojo.getSpecialze(), R.drawable.gentalman);
                    modelArrayList.add(model);

                    AppointmentAdapter historyAdapter = new AppointmentAdapter(modelArrayList, PatientAppointmentActivity.this);
                    appointment_recycle_view.setLayoutManager(new LinearLayoutManager(PatientAppointmentActivity.this,
                            LinearLayout.VERTICAL, false));
                    appointment_recycle_view.setAdapter(historyAdapter);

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

