package com.doctorappointment.doctor.doctorappointment.doctor_home;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;
import com.doctorappointment.doctor.doctorappointment.patient_home.PatientHomeModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class DoctorHomeAdapter extends RecyclerView.Adapter<DoctorHomeAdapter.MyViewHolder> {

    private ArrayList<DoctorHomeModel> arrayList;
    private Context context;
    private LayoutInflater inflater;

    public DoctorHomeAdapter() {
    }

    public DoctorHomeAdapter(ArrayList<DoctorHomeModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view=inflater.inflate(R.layout.patient_home_view,null,false);
        DoctorHomeAdapter.MyViewHolder myViewHolder=new DoctorHomeAdapter.MyViewHolder(view);

        return myViewHolder;

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {

        myViewHolder.imageView_circle.setImageResource(arrayList.get(i).getImageView_circle());
        myViewHolder.text_homeView.setText(arrayList.get(i).getText_homeView());
        myViewHolder.text_doc_name.setText(arrayList.get(i).getDoctor_name());
        myViewHolder.text_doc_edu.setText(arrayList.get(i).getDoctor_edu());
        myViewHolder.text_knowMore.setText(arrayList.get(i).getText_knowMore());
        myViewHolder.text_took_quiz.setText(arrayList.get(i).getText_took_quiz());
        myViewHolder.image_blood_test.setImageResource(arrayList.get(i).getImage_blood_test());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
        TextView text_homeView,text_doc_name,text_doc_edu,text_knowMore,text_took_quiz;
        CircleImageView imageView_circle;
        ImageView image_blood_test;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            text_homeView = itemView.findViewById(R.id.text_homeView);
            text_doc_name = itemView.findViewById(R.id.text_doc_name);
            text_doc_edu = itemView.findViewById(R.id.text_doc_edu);
            text_knowMore = itemView.findViewById(R.id.text_knowMore);
            text_took_quiz = itemView.findViewById(R.id.text_took_quiz);
            imageView_circle = itemView.findViewById(R.id.imageView_circle);
            image_blood_test = itemView.findViewById(R.id.image_blood_test);
        }
    }
}
