package com.doctorappointment.doctor.doctorappointment.doctor_home;

public class DoctorHomeModel {

    private String text_homeView, doctor_name, doctor_edu, text_knowMore, text_took_quiz;
    private int imageView_circle, image_blood_test;


    public DoctorHomeModel() {
    }

    public DoctorHomeModel(String text_homeView, String doctor_name, String doctor_edu, String text_knowMore, String text_took_quiz, int imageView_circle, int image_blood_test) {
        this.text_homeView = text_homeView;
        this.doctor_name = doctor_name;
        this.doctor_edu = doctor_edu;
        this.text_knowMore = text_knowMore;
        this.text_took_quiz = text_took_quiz;
        this.imageView_circle = imageView_circle;
        this.image_blood_test = image_blood_test;
    }


    public String getText_homeView() {
        return text_homeView;
    }

    public void setText_homeView(String text_homeView) {
        this.text_homeView = text_homeView;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getDoctor_edu() {
        return doctor_edu;
    }

    public void setDoctor_edu(String doctor_edu) {
        this.doctor_edu = doctor_edu;
    }

    public String getText_knowMore() {
        return text_knowMore;
    }

    public void setText_knowMore(String text_knowMore) {
        this.text_knowMore = text_knowMore;
    }

    public String getText_took_quiz() {
        return text_took_quiz;
    }

    public void setText_took_quiz(String text_took_quiz) {
        this.text_took_quiz = text_took_quiz;
    }

    public int getImageView_circle() {
        return imageView_circle;
    }

    public void setImageView_circle(int imageView_circle) {
        this.imageView_circle = imageView_circle;
    }

    public int getImage_blood_test() {
        return image_blood_test;
    }

    public void setImage_blood_test(int image_blood_test) {
        this.image_blood_test = image_blood_test;
    }
}
