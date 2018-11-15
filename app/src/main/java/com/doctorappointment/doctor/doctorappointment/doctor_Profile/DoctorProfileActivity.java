package com.doctorappointment.doctor.doctorappointment.doctor_Profile;

import android.support.annotation.NonNull;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorPojoSignUp;
import com.firebase.client.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.json.JSONException;
import org.json.JSONObject;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorProfileActivity extends AppCompatActivity {

    private TextView text_doctor_name, textView_doctor_email, textView_doctor_Mobile,
            text_doctor_quaification, textView_Specialize, textView_doctor_State;
    private CircleImageView imageView_doctor;
    private Button button_doctor_back;

    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_profile);

        imageView_doctor = findViewById(R.id.imageView_doctor);

        text_doctor_name = findViewById(R.id.text_doctor_name);
        textView_doctor_email = findViewById(R.id.textView_doctor_email);
        textView_doctor_Mobile = findViewById(R.id.textView_doctor_Mobile);
        text_doctor_quaification = findViewById(R.id.text_doctor_quaification);
        textView_Specialize = findViewById(R.id.textView_Specialize);
        textView_doctor_State = findViewById(R.id.textView_doctor_State);
        button_doctor_back = findViewById(R.id.button_doctor_back);

        Toolbar toolbar = findViewById(R.id.toolbar_doctor_profile);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Doctor Profile");

        reference = FirebaseDatabase.getInstance().getReference("Doctor");

        Bundle bundle = getIntent().getExtras();
        final String email = bundle.getString("docMail");

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    DoctorPojoSignUp pojoSignUp =postSnapshot.getValue(DoctorPojoSignUp.class);

                    if (pojoSignUp.getEmail().equals(email)) {

                        text_doctor_name.setText(pojoSignUp.getName());
                        textView_doctor_email.setText(pojoSignUp.getEmail());
                        textView_doctor_Mobile.setText(pojoSignUp.getContact());
                        text_doctor_quaification.setText(pojoSignUp.getQualification());
                        textView_Specialize.setText(pojoSignUp.getSpecialze());
                        textView_doctor_State.setText(pojoSignUp.getState());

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
