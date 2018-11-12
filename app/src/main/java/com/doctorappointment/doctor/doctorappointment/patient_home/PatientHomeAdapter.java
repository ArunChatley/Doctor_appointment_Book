package com.doctorappointment.doctor.doctorappointment.patient_home;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.doctorappointment.doctor.doctorappointment.R;

import java.util.ArrayList;

public class PatientHomeAdapter extends RecyclerView.Adapter<PatientHomeAdapter.MyViewHolder> {

    private ArrayList arrayList;
    private Context context;
    private LayoutInflater inflater;

    public PatientHomeAdapter() {
    }

    public PatientHomeAdapter(ArrayList arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view=inflater.inflate(R.layout.patient_home_view,null,false);
        PatientHomeAdapter.MyViewHolder myViewHolder=new PatientHomeAdapter.MyViewHolder(view);

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {

    }

    @Override
    public int getItemCount() {
        return 10;
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
