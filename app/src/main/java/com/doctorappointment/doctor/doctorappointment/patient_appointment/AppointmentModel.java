package com.doctorappointment.doctor.doctorappointment.patient_appointment;

public class AppointmentModel {

    private String doctor_name,doctor_education,doctor_experience;
    private int doctor_image;

    public AppointmentModel() {
    }



    public AppointmentModel(String doctor_name, String doctor_education, String doctor_experience, int doctor_image) {
        this.doctor_name = doctor_name;
        this.doctor_education = doctor_education;
        this.doctor_experience = doctor_experience;
        this.doctor_image = doctor_image;
    }


    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getDoctor_education() {
        return doctor_education;
    }

    public void setDoctor_education(String doctor_education) {
        this.doctor_education = doctor_education;
    }

    public String getDoctor_experience() {
        return doctor_experience;
    }

    public void setDoctor_experience(String doctor_experience) {
        this.doctor_experience = doctor_experience;
    }

    public int getDoctor_image() {
        return doctor_image;
    }

    public void setDoctor_image(int doctor_image) {
        this.doctor_image = doctor_image;
    }
}
