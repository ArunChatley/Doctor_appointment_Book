package com.doctorappointment.doctor.doctorappointment.doctor_home;

import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_Profile.DoctorProfileActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_history.DoctorHistoryActivity;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;
import com.doctorappointment.doctor.doctorappointment.patient_appointment.PatientAppointmentActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeActivity;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeActivity;
import com.doctorappointment.doctor.doctorappointment.patient_profile.PatientProfileActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorHomeActivity extends AppCompatActivity {

    private DrawerLayout drawer_layout_doctor;
    private FirebaseAuth.AuthStateListener authListener;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_home);

        drawer_layout_doctor = findViewById(R.id.drawer_layout_doctor);
        NavigationView navigationView = findViewById(R.id.nav_view_doc);

        Toolbar toolbar = findViewById(R.id.toolbar_doctor_home);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.drawable.ic_menu_black_24dp);

        auth = FirebaseAuth.getInstance();
        final FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        authListener = new FirebaseAuth.AuthStateListener() {
            @Override
            public void onAuthStateChanged(@NonNull FirebaseAuth firebaseAuth) {
                FirebaseUser user = firebaseAuth.getCurrentUser();
                if (user == null) {
                    startActivity(new Intent(DoctorHomeActivity.this, LoginActivity.class));
                    finish();
                }
            }
        };

        drawer_layout_doctor.addDrawerListener(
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
                                Toast.makeText(DoctorHomeActivity.this, "This is Home Page", Toast.LENGTH_SHORT).show();
                                drawer_layout_doctor.closeDrawers();
                                return true;

//                            case R.id.nav_about_us:
//                                Toast.makeText(DoctorHomeActivity.this, "nav_about_us", Toast.LENGTH_SHORT).show();
//                                drawer_layout_doctor.closeDrawers();
//                                return true;

                            case R.id.nav_doctor_profile:
                                startActivity(new Intent(DoctorHomeActivity.this, DoctorProfileActivity.class));
                                drawer_layout_doctor.closeDrawers();
                                return true;

                            case R.id.nav_patient_History:
                                startActivity(new Intent(DoctorHomeActivity.this, DoctorHistoryActivity.class));
                                drawer_layout_doctor.closeDrawers();
                                return true;

//                            case R.id.nav_share:
//                                Toast.makeText(DoctorHomeActivity.this, "nav_share", Toast.LENGTH_SHORT).show();
//                                drawer_layout_doctor.closeDrawers();
//                                return true;

                            case R.id.nav_Logout:
                                Toast.makeText(DoctorHomeActivity.this, "Log Out", Toast.LENGTH_SHORT).show();
                                drawer_layout_doctor.closeDrawers();
                                signOut();
                                return true;
                        }

                        return true;
                    }
                });


        View headerView = navigationView.getHeaderView(0);
        CircleImageView img_profile_nav = headerView.findViewById(R.id.img_profile_nav_doc);


    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                drawer_layout_doctor.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void signOut() {
//        progressBar_MainActivity.setVisibility(View.GONE);
        auth.signOut();
        startActivity(new Intent(DoctorHomeActivity.this, LoginActivity.class));
        finish();


    }
}
