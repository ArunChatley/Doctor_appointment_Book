package com.doctorappointment.doctor.doctorappointment.doctor_history;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.doctorappointment.doctor.doctorappointment.R;

import java.util.ArrayList;

public class DoctorHistoryAdapter extends RecyclerView.Adapter<DoctorHistoryAdapter.MyViewHolder> {

    private ArrayList<DoctorHistoryModel> arrayList;
    private Context context;
    private LayoutInflater layoutInflater;

    public DoctorHistoryAdapter() {
    }

    public DoctorHistoryAdapter(ArrayList<DoctorHistoryModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view=layoutInflater.inflate(R.layout.doctor_history_view,null,false);
        DoctorHistoryAdapter.MyViewHolder myViewHolder=new DoctorHistoryAdapter.MyViewHolder(view);

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {
        myViewHolder.imageView_doctorHistory.setImageResource(arrayList.get(i).getImageView_doctorHistory());
        myViewHolder.patient_name.setText(arrayList.get(i).getPatient_name());
        myViewHolder.patient_contact.setText(arrayList.get(i).getPatient_contact());
        myViewHolder.patient_email.setText(arrayList.get(i).getPatient_email());
        myViewHolder.patient_age.setText(arrayList.get(i).getPatient_age());
        myViewHolder.patient_city.setText(arrayList.get(i).getPatient_city());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        ImageView imageView_doctorHistory;
        TextView patient_name,patient_contact,patient_email,patient_age,patient_city;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView_doctorHistory=itemView.findViewById(R.id.imageView_doctorHistory);
            patient_name=itemView.findViewById(R.id.patient_name);
            patient_contact=itemView.findViewById(R.id.patient_contact);
            patient_email=itemView.findViewById(R.id.patient_email);
            patient_age=itemView.findViewById(R.id.patient_age);
            patient_city=itemView.findViewById(R.id.patient_city);
        }
    }
}
