package com.doctorappointment.doctor.doctorappointment.doctor_home;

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
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.doctor_Profile.DoctorProfileActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_history.DoctorHistoryActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_sign_up.DoctorPojoSignUp;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;
import com.doctorappointment.doctor.doctorappointment.patient_appointment.PatientAppointmentActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeActivity;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeAdapter;
import com.doctorappointment.doctor.doctorappointment.doctor_home.DoctorHomeModel;
import com.doctorappointment.doctor.doctorappointment.patient_profile.PatientProfileActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorHomeActivity extends AppCompatActivity {

    private DrawerLayout drawer_layout_doctor;
    private FirebaseAuth.AuthStateListener authListener;
    private FirebaseAuth auth;
    private DatabaseReference reference;
    private RecyclerView recyclerView_doctor;
    private ArrayList<DoctorHomeModel> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_home);

        recyclerView_doctor=findViewById(R.id.recyclerView_doctor);
        drawer_layout_doctor = findViewById(R.id.drawer_layout_doctor);
        NavigationView navigationView = findViewById(R.id.nav_view_doc);

        Toolbar toolbar = findViewById(R.id.toolbar_doctor_home);
        setSupportActionBar(toolbar);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.drawable.ic_menu_black_24dp);

        reference = FirebaseDatabase.getInstance().getReference("Doctor");
       Bundle bundle=getIntent().getExtras();
      final String mail= bundle.getString("docEmail");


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
                                startActivity(new Intent(DoctorHomeActivity.this, DoctorProfileActivity.class)
                                        .putExtra("docMail",mail));
                                drawer_layout_doctor.closeDrawers();
//                                Toast.makeText(DoctorHomeActivity.this, ""+mail.toString(), Toast.LENGTH_SHORT).show();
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
                                final ProgressDialog dialog=new ProgressDialog(DoctorHomeActivity.this);
                                dialog.setMessage("Loading.........");
                                dialog.setCancelable(false);
                                dialog.setCanceledOnTouchOutside(true);
                                dialog.show();

                                Toast.makeText(DoctorHomeActivity.this, "Log Out", Toast.LENGTH_SHORT).show();
                                drawer_layout_doctor.closeDrawers();
                                signOut();
                                dialog.dismiss();
                                return true;
                        }

                        return true;
                    }
                });


        View headerView = navigationView.getHeaderView(0);
        CircleImageView img_profile_nav = headerView.findViewById(R.id.img_profile_nav_doc);
        final TextView navhead_doctor_name=headerView.findViewById(R.id.navhead_doctor_name);
        final TextView navhead_doctor_email=headerView.findViewById(R.id.navhead_doctor_email);

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    DoctorPojoSignUp pojoSignUp =postSnapshot.getValue(DoctorPojoSignUp.class);

                    if (pojoSignUp.getEmail().equals(mail)) {

                        navhead_doctor_name.setText(pojoSignUp.getName());
                        navhead_doctor_email.setText(pojoSignUp.getEmail());


                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });

        DoctorHomeAdapter homeAdapter = new DoctorHomeAdapter(getHome(),DoctorHomeActivity.this);
        recyclerView_doctor.setLayoutManager(new LinearLayoutManager(DoctorHomeActivity.this,
                LinearLayout.VERTICAL,false));
        recyclerView_doctor.setAdapter(homeAdapter);


    }

    private ArrayList<DoctorHomeModel> getHome() {
        arrayList =new ArrayList<DoctorHomeModel>();

        DoctorHomeModel model=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model1=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model2=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model3=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model4=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model5=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
                "Dr.Thrivikram...S","Diabetologist","Know More About Insulin \n" +
                "Resistance!","1056 people took this quiz",R.drawable.gentalman,
                R.drawable.blood_test);

        DoctorHomeModel model6=new DoctorHomeModel("Insulin resistance and Type 2diabetes are one and the same thing.True and false?Take......",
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
                drawer_layout_doctor.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void signOut() {
//        progressBar_MainActivity.setVisibility(View.GONE);


        auth.signOut();
        startActivity(new Intent(DoctorHomeActivity.this, LoginActivity.class));
//        dialog.dismiss();
        finish();


    }
}
