package com.doctorappointment.doctor.doctorappointment.doctor_history;

public class DoctorHistoryModel {

    private int imageView_doctorHistory;
    private String patient_name,patient_contact,patient_email,patient_age,patient_city;


    public DoctorHistoryModel() {
    }

    public DoctorHistoryModel(String patient_name, String patient_contact, String patient_email, String patient_age, String patient_city) {
        this.patient_name = patient_name;
        this.patient_contact = patient_contact;
        this.patient_email = patient_email;
        this.patient_age = patient_age;
        this.patient_city = patient_city;
    }

    public DoctorHistoryModel(int imageView_doctorHistory, String patient_name, String patient_contact, String patient_email, String patient_age, String patient_city) {
        this.imageView_doctorHistory = imageView_doctorHistory;
        this.patient_name = patient_name;
        this.patient_contact = patient_contact;
        this.patient_email = patient_email;
        this.patient_age = patient_age;
        this.patient_city = patient_city;
    }

    public int getImageView_doctorHistory() {
        return imageView_doctorHistory;
    }

    public void setImageView_doctorHistory(int imageView_doctorHistory) {
        this.imageView_doctorHistory = imageView_doctorHistory;
    }

    public String getPatient_name() {
        return patient_name;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    public String getPatient_contact() {
        return patient_contact;
    }

    public void setPatient_contact(String patient_contact) {
        this.patient_contact = patient_contact;
    }

    public String getPatient_email() {
        return patient_email;
    }

    public void setPatient_email(String patient_email) {
        this.patient_email = patient_email;
    }

    public String getPatient_age() {
        return patient_age;
    }

    public void setPatient_age(String patient_age) {
        this.patient_age = patient_age;
    }

    public String getPatient_city() {
        return patient_city;
    }

    public void setPatient_city(String patient_city) {
        this.patient_city = patient_city;
    }
}
