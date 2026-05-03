package com.eidipaw.contactsapp.model;

public class Contact {
    private int id;
    private String FName;
    private String LName;
    private String phoneNo;

    public Contact(int id, String FName, String LName, String phoneNo){
        this.id = id;
        this.FName = FName;
        this.LName = LName;
        this.phoneNo = phoneNo;
    }

    public Contact(int id){
        this.id = id;
    }

    public Contact(String FName, String LName, String phoneNo){
        this.FName = FName;
        this.LName = LName;
        this.phoneNo = phoneNo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFName() {
        return FName;
    }

    public void setFName(String FName) {
        this.FName = FName;
    }

    public String getLName() {
        return LName;
    }

    public void setLName(String LName) {
        this.LName = LName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setName(String FName, String LName){
        this.FName = FName;
        this.LName = LName;
    }

    public String getName(){
        return FName + " " + LName;
    }

    public String toString(){
        return FName + " " + LName;
    }
}
