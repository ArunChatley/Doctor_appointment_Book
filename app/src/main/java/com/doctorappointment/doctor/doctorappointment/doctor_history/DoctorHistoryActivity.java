package com.doctorappointment.doctor.doctorappointment.doctor_history;

import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeAdapter;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeModel;

import java.util.ArrayList;

public class DoctorHistoryActivity extends AppCompatActivity {

    private RecyclerView doctor_history_recyclerView;
    private ArrayList<DoctorHistoryModel> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_history);

        doctor_history_recyclerView=findViewById(R.id.doctor_history_recyclerView);


        Toolbar toolbar = findViewById(R.id.toolbar_doctor_history);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Patient History");

        DoctorHistoryAdapter historyAdapter = new DoctorHistoryAdapter(getHome(),DoctorHistoryActivity.this);
        doctor_history_recyclerView.setLayoutManager(new LinearLayoutManager(DoctorHistoryActivity.this,
                LinearLayout.VERTICAL,false));
        doctor_history_recyclerView.setAdapter(historyAdapter);
    }

    private ArrayList<DoctorHistoryModel> getHome() {

        arrayList =new ArrayList<DoctorHistoryModel>();

        DoctorHistoryModel historyModel=new DoctorHistoryModel(R.drawable.gentalman,
                "Suraj kumar","9876543210","Suraj@gmail.com",
                "26","Delhi");

        DoctorHistoryModel historyModel1=new DoctorHistoryModel(R.drawable.gentalman,
                "Suraj kumar","9876543210","Suraj@gmail.com",
                "26","Delhi");

        DoctorHistoryModel historyModel2=new DoctorHistoryModel(R.drawable.gentalman,
                "Suraj kumar","9876543210","Suraj@gmail.com",
                "26","Delhi");
        DoctorHistoryModel historyModel3=new DoctorHistoryModel(R.drawable.gentalman,
                "Suraj kumar","9876543210","Suraj@gmail.com",
                "26","Delhi");
        DoctorHistoryModel historyModel4=new DoctorHistoryModel(R.drawable.gentalman,
                "Suraj kumar","9876543210","Suraj@gmail.com",
                "26","Delhi");

        arrayList.add(historyModel);
        arrayList.add(historyModel1);
        arrayList.add(historyModel2);
        arrayList.add(historyModel3);
        arrayList.add(historyModel4);
        return arrayList;
    }


}
