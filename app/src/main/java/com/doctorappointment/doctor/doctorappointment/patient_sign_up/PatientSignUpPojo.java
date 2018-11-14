package com.doctorappointment.doctor.doctorappointment.patient_sign_up;

public class PatientSignUpPojo {

    private  String userName, contact, email, age, city, state, password;


    public PatientSignUpPojo() {
    }

    public PatientSignUpPojo(String userName, String contact, String email, String age, String city, String state, String password) {
        this.userName = userName;
        this.contact = contact;
        this.email = email;
        this.age = age;
        this.city = city;
        this.state = state;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
