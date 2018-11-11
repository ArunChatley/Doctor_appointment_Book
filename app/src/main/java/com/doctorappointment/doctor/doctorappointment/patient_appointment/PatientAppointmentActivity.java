package com.doctorappointment.doctor.doctorappointment.patient_appointment;

import android.support.v7.app.ActionBar;
import  android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.LinearLayout;

import com.doctorappointment.doctor.doctorappointment.R;

import java.util.ArrayList;

public class PatientAppointmentActivity extends AppCompatActivity {

    private RecyclerView appointment_recycle_view;
    private ArrayList<AppointmentModel> modelArrayList=new ArrayList<AppointmentModel>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_appointment);

        Toolbar toolbar = findViewById(R.id.toolbar_patient_appointment);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Book Appointment");

        appointment_recycle_view=findViewById(R.id.appointment_recycle_view);

        AppointmentAdapter appointmentAdapter=new AppointmentAdapter(MyAppointmentList(),PatientAppointmentActivity.this);
        appointment_recycle_view.setLayoutManager(new LinearLayoutManager(PatientAppointmentActivity.this,
                LinearLayout.VERTICAL, false));
        appointment_recycle_view.setAdapter(appointmentAdapter);

    }

    private ArrayList<AppointmentModel> MyAppointmentList() {

        AppointmentModel appointmentModel=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel1=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel2=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel3=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel4=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel5=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);
        AppointmentModel appointmentModel6=new AppointmentModel("Suraj Shri Vastav","DHMS(Hons.)","Homeopath-Specializes in Treatment of Dengue fever",R.drawable.gentalman);

        modelArrayList.add(appointmentModel);
        modelArrayList.add(appointmentModel1);
        modelArrayList.add(appointmentModel2);
        modelArrayList.add(appointmentModel3);
        modelArrayList.add(appointmentModel4);
        modelArrayList.add(appointmentModel5);
        modelArrayList.add(appointmentModel6);
        return modelArrayList;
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
