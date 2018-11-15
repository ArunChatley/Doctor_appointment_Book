package com.doctorappointment.doctor.doctorappointment.doctor_history;

import android.support.annotation.NonNull;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeAdapter;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeModel;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpPojo;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class DoctorHistoryActivity extends AppCompatActivity {

    private RecyclerView doctor_history_recyclerView;
    private ArrayList<DoctorHistoryModel> arrayList;
    private FirebaseDatabase database;
    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_history);

        database=FirebaseDatabase.getInstance();
        reference=database.getReference("User");

        doctor_history_recyclerView=findViewById(R.id.doctor_history_recyclerView);


        Toolbar toolbar = findViewById(R.id.toolbar_doctor_history);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Patient History");

        getHome();


    }

    private ArrayList<DoctorHistoryModel> getHome() {

        arrayList =new ArrayList<DoctorHistoryModel>();

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    PatientSignUpPojo pojo = postSnapshot.getValue(PatientSignUpPojo.class);

                    DoctorHistoryModel doctorHistoryModel=new DoctorHistoryModel(R.drawable.gentalman,
                            pojo.getUserName(),pojo.getContact(),pojo.getEmail(),pojo.getAge(),
                            pojo.getCity());
                    arrayList.add(doctorHistoryModel);


                    DoctorHistoryAdapter historyAdapter = new DoctorHistoryAdapter(arrayList,DoctorHistoryActivity.this);
                    doctor_history_recyclerView.setLayoutManager(new LinearLayoutManager(DoctorHistoryActivity.this,
                            LinearLayout.VERTICAL,false));
                    doctor_history_recyclerView.setAdapter(historyAdapter);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });
        return arrayList;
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
