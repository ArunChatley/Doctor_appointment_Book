package com.doctorappointment.doctor.doctorappointment.splash_screen;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.login_page.LoginActivity;

public class SplashScreenActivity extends AppCompatActivity {


    private ImageView img;
    private Animation animation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        img=findViewById(R.id.imgLogo);
        animation = AnimationUtils.loadAnimation(this,R.anim.translate);
        img.setAnimation(animation);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run()
            {
                startActivity(new Intent(SplashScreenActivity.this,LoginActivity.class));
                finish();
            }
        },3000);

    }
}
