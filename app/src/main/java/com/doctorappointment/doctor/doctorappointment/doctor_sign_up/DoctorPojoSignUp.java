package com.doctorappointment.doctor.doctorappointment.doctor_sign_up;

public class DoctorPojoSignUp {

    private String name, contact, email, qualification, specialze, city, state, password;

    public DoctorPojoSignUp() {
    }

    public DoctorPojoSignUp(String name, String contact, String email, String qualification, String specialze, String city, String state, String password) {
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.qualification = qualification;
        this.specialze = specialze;
        this.city = city;
        this.state = state;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getSpecialze() {
        return specialze;
    }

    public void setSpecialze(String specialze) {
        this.specialze = specialze;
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
