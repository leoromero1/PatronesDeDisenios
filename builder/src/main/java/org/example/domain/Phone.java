package org.example.domain;

public class Phone {
    private String number;
    private String ext;
    private String phoneType;

    public Phone() {
    }

    public Phone(String number, String phoneType, String ext) {
        this.number = number;
        this.ext = ext;
        this.phoneType = phoneType;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getExt() {
        return ext;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public String getPhoneType() {
        return phoneType;
    }

    public void setPhoneType(String phoneType) {
        this.phoneType = phoneType;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "numero=" + number +
                ", extension=" + ext +
                ", tipo teléfono=" + phoneType +
                '}';
    }
}
