package com.doctorappointment.doctor.doctorappointment.patient_home;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;
import com.doctorappointment.doctor.doctorappointment.patient_appointment.PatientAppointmentActivity;
import com.doctorappointment.doctor.doctorappointment.patient_profile.PatientProfileActivity;
import com.doctorappointment.doctor.doctorappointment.patient_sign_up.PatientSignUpPojo;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class PatientHomeActivity extends AppCompatActivity {

    private DrawerLayout mDrawerLayout;
    private RecyclerView patient_home_recyclerView;
    private ArrayList<PatientHomeModel> arrayList;
    private FirebaseAuth.AuthStateListener authListener;
    private FirebaseAuth auth;
    private DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_home);

        mDrawerLayout = findViewById(R.id.drawer_layout);
        patient_home_recyclerView=findViewById(R.id.patient_home_recyclerView);



        NavigationView navigationView = findViewById(R.id.nav_view);

        Toolbar toolbar = findViewById(R.id.toolbar_patient_home);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.drawable.ic_menu_black_24dp);

        reference = FirebaseDatabase.getInstance().getReference("User");
        Bundle bundle=getIntent().getExtras();
        final String mail= bundle.getString("docEmail");

        auth = FirebaseAuth.getInstance();
        final FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        authListener = new FirebaseAuth.AuthStateListener() {
            @Override
            public void onAuthStateChanged(@NonNull FirebaseAuth firebaseAuth) {
                FirebaseUser user = firebaseAuth.getCurrentUser();
                if (user == null) {
                    startActivity(new Intent(PatientHomeActivity.this, LoginActivity.class));
                    finish();
                }
            }
        };


        mDrawerLayout.addDrawerListener(
                new DrawerLayout.DrawerListener() {
                    @Override
                    public void onDrawerSlide(View drawerView, float slideOffset) {
                        // Respond when the drawer's position changes
                    }

                    @Override
                    public void onDrawerOpened(View drawerView) {
                        // Respond when the drawer is opened
                    }

                    @Override
                    public void onDrawerClosed(View drawerView) {
                        // Respond when the drawer is closed
                    }

                    @Override
                    public void onDrawerStateChanged(int newState) {
                        // Respond when the drawer motion state changes
                    }
                }
        );

        navigationView.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(MenuItem menuItem) {

//menuItem.setChecked(true); // it is for when nav drawer item is checked and it shows by changing colour
                        switch (menuItem.getItemId()) {

                            case R.id.nav_home:
                                Toast.makeText(PatientHomeActivity.this, "This is Home Page", Toast.LENGTH_SHORT).show();
                                mDrawerLayout.closeDrawers();
                                return true;

//                            case R.id.nav_about_us:
//                                Toast.makeText(PatientHomeActivity.this, "nav_about_us", Toast.LENGTH_SHORT).show();
//                                mDrawerLayout.closeDrawers();
//                                return true;

                            case R.id.nav_patient_profile:
                                startActivity(new Intent(PatientHomeActivity.this, PatientProfileActivity.class)
                                        .putExtra("docMail",mail));
                                mDrawerLayout.closeDrawers();
                                return true;

                            case R.id.nav_patient_appointment_History:
                                startActivity(new Intent(PatientHomeActivity.this, PatientAppointmentActivity.class));
                                mDrawerLayout.closeDrawers();
                                return true;

//                            case R.id.nav_share:
//                                Toast.makeText(PatientHomeActivity.this, "nav_share", Toast.LENGTH_SHORT).show();
//                                mDrawerLayout.closeDrawers();
//                                return true;

                            case R.id.nav_Logout:
                                final ProgressDialog dialog=new ProgressDialog(PatientHomeActivity.this);
                                dialog.setMessage("Loading.........");
                                dialog.setCancelable(false);
                                dialog.setCanceledOnTouchOutside(true);
                                dialog.show();

                                Toast.makeText(PatientHomeActivity.this, "Log Out", Toast.LENGTH_SHORT).show();
                                mDrawerLayout.closeDrawers();
                                signOut();
                                dialog.dismiss();
//                                startActivity(new Intent(PatientHomeActivity.this, LoginActivity.class));
//                                finish();
                                return true;
                        }

                        return true;
                    }
                });


        View headerView = navigationView.getHeaderView(0);
        CircleImageView img_profile_nav = headerView.findViewById(R.id.img_profile_nav);
        final TextView navhead_patient_name = headerView.findViewById(R.id.navhead_patient_name);
        final TextView navhead_patient_email = headerView.findViewById(R.id.navhead_patient_email);


        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    PatientSignUpPojo pojoSignUp =postSnapshot.getValue(PatientSignUpPojo.class);

                    if (pojoSignUp.getEmail().equals(mail)) {

                        navhead_patient_name.setText(pojoSignUp.getUserName());
                        navhead_patient_email.setText(pojoSignUp.getEmail());

                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });



        PatientHomeAdapter homeAdapter = new PatientHomeAdapter(getHome(),PatientHomeActivity.this);
        patient_home_recyclerView.setLayoutManager(new LinearLayoutManager(PatientHomeActivity.this,
                LinearLayout.VERTICAL,false));
        patient_home_recyclerView.setAdapter(homeAdapter);

    }

    private ArrayList<PatientHomeModel> getHome() {
        arrayList =new ArrayList<PatientHomeModel>();

        PatientHomeModel model=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model1=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model2=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model3=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model4=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model5=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        PatientHomeModel model6=new PatientHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        arrayList.add(model);
        arrayList.add(model1);
        arrayList.add(model2);
        arrayList.add(model3);
        arrayList.add(model4);
        arrayList.add(model5);
        arrayList.add(model6);

        return arrayList;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                mDrawerLayout.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private void signOut() {
//        progressBar_MainActivity.setVisibility(View.GONE);



        auth.signOut();
        startActivity(new Intent(PatientHomeActivity.this,LoginActivity.class));
//        dialog.dismiss();
        finish();


    }



}
