package Model;

import java.util.Date;

public class Employe {

    private int id;
    private String nom;
    private String gender;
    private int age;
    private String groupBlood;
    private String contact;
    private String qualification;
    private Date doj;
    private String adresse;
    private byte[] photo;

//    public Employe(Byte photo){
//        this.photo = photo;
//    }
    public Employe(int id, String nom, String gender, int age, String groupBlood, String contact, String qualification, Date doj, String adresse, byte[] photo){
        this.id = id;
        this.nom = nom;
        this.gender = gender;
        this.age = age;
        this.groupBlood = groupBlood;
        this.contact = contact;
        this.qualification = qualification;
        this.doj = doj;
        this.adresse = adresse;
        this.photo = photo;
    }

    public Employe(int id, byte[] photo) {
        this.id = id;
        this.photo = photo;
    }

    public Employe(String nom, String Gender, int age, String groupBlood, String contact, String qualification, java.sql.Date doj, String adresse) {
        this.nom = nom;
        gender = Gender;
        this.gender = gender;
        this.age = age;
        this.groupBlood = groupBlood;
        this.contact = contact;
        this.qualification = qualification;
        this.doj = doj;
        this.adresse = adresse;
    }

    public Employe(int id, String nom, String gender, int age, String groupBlood, String contact, String qualification, java.sql.Date doj, String adresse) {
        this.id = id;
        this.nom = nom;
        this.gender = gender;
        this.age = age;
        this.groupBlood = groupBlood;
        this.contact = contact;
        this.qualification = qualification;
        this.doj = doj;
        this.adresse = adresse;
    }

    public Employe(int id) {
        this.id = id;
    }

    public Employe(String nom, String gender, int age, String groupBlood, String contact, String qualification, java.sql.Date doj, String adresse, byte[] photo) {
        this.nom = nom;
        this.gender = gender;
        this.age = age;
        this.groupBlood = groupBlood;
        this.contact = contact;
        this.qualification = qualification;
        this.doj = doj;
        this.adresse = adresse;
        this.photo = photo;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getGroupBlood() {
        return groupBlood;
    }
    public void setGroupBlood(String groupBlood) {
        this.groupBlood = groupBlood;
    }

    public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getQualification() {
        return qualification;
    }
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public Date getDoj() {
        return doj;
    }
    public void setDoj(Date doj) {
        this.doj = doj;
    }

    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public byte[] getPhoto() {
        return this.photo;
    }
    public void setPhoto(byte[] photo){
        this.photo = photo;
    }
//
//    public Object getPhoto() {
//        return null;
//    }
}
