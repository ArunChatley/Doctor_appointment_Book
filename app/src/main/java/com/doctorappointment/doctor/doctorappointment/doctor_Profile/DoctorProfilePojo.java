package com.doctorappointment.doctor.doctorappointment.doctor_Profile;

public class DoctorProfilePojo {

    private String docName,docEmail,docContact,docEdu,docSpecialization,docState;


    public DoctorProfilePojo() {
    }

    public DoctorProfilePojo(String docName, String docEmail, String docContact, String docEdu, String docSpecialization, String docState) {
        this.docName = docName;
        this.docEmail = docEmail;
        this.docContact = docContact;
        this.docEdu = docEdu;
        this.docSpecialization = docSpecialization;
        this.docState = docState;
    }

    public String getDocName() {
        return docName;
    }

    public void setDocName(String docName) {
        this.docName = docName;
    }

    public String getDocEmail() {
        return docEmail;
    }

    public void setDocEmail(String docEmail) {
        this.docEmail = docEmail;
    }

    public String getDocContact() {
        return docContact;
    }

    public void setDocContact(String docContact) {
        this.docContact = docContact;
    }

    public String getDocEdu() {
        return docEdu;
    }

    public void setDocEdu(String docEdu) {
        this.docEdu = docEdu;
    }

    public String getDocSpecialization() {
        return docSpecialization;
    }

    public void setDocSpecialization(String docSpecialization) {
        this.docSpecialization = docSpecialization;
    }

    public String getDocState() {
        return docState;
    }

    public void setDocState(String docState) {
        this.docState = docState;
    }
}
