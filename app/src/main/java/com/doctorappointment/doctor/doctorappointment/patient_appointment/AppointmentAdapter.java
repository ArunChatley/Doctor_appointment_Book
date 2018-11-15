package com.doctorappointment.doctor.doctorappointment.patient_appointment;

import android.content.Context;
import android.content.DialogInterface;
import android.support.annotation.NonNull;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.doctorappointment.doctor.doctorappointment.R;

import java.util.ArrayList;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.MyViewHolder> {
    private ArrayList<AppointmentModel> arrayList;
    private Context context;
    private LayoutInflater layoutInflater;
    private AlertDialog.Builder aBuilder;

    public AppointmentAdapter() {
    }

    public AppointmentAdapter(ArrayList<AppointmentModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view = layoutInflater.inflate(R.layout.appointment_book_view, null, false);
        AppointmentAdapter.MyViewHolder myViewHolder = new AppointmentAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {

        myViewHolder.imageView_appointment.setImageResource(arrayList.get(i).getDoctor_image());
        myViewHolder.textview_doctor_name.setText(arrayList.get(i).getDoctor_name());
        myViewHolder.text_education.setText(arrayList.get(i).getDoctor_education());
        myViewHolder.text_experience.setText(arrayList.get(i).getDoctor_experience());

        myViewHolder.button_call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                aBuilder = new AlertDialog.Builder(context, R.style.AlertDialogStyle);
                aBuilder.setMessage("This call is for appointment-realated enquiries.Do you want to proceed with the call?");
                aBuilder.setCancelable(false);
                aBuilder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Toast.makeText(context, "Calling.....", Toast.LENGTH_SHORT).show();
                    }
                });
                aBuilder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                aBuilder.show();


            }
        });

        myViewHolder.button_book.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                aBuilder = new AlertDialog.Builder(context, R.style.AlertDialogStyle);
                aBuilder.setMessage("Do you really want to book appointment then proceed");
                aBuilder.setCancelable(false);
                aBuilder.setPositiveButton("Book", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Toast.makeText(context, "Your appointment has booked successfully\nOur doctor will contact you soon", Toast.LENGTH_SHORT).show();
                    }
                });
                aBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                aBuilder.show();

            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView_appointment;
        TextView textview_doctor_name, text_education, text_experience;
        Button button_call, button_book;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView_appointment = itemView.findViewById(R.id.imageView_appointment);
            textview_doctor_name = itemView.findViewById(R.id.textview_doctor_name);
            text_education = itemView.findViewById(R.id.text_education);
            text_experience = itemView.findViewById(R.id.text_experience);
            button_call = itemView.findViewById(R.id.button_call);
            button_book = itemView.findViewById(R.id.button_book);
        }
    }
}
