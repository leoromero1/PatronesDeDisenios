package org.example.domain;

public class Address {
    private String adrress;
    private String city;
    private String country;
    private long cp;

    public Address() {
    }

    public Address(String adrress,String city, String country, long cp ) {
        this.adrress = adrress;
        this.city = city;
        this.country = country;
        this.cp = cp;
    }

    public String getAdrress() {
        return adrress;
    }

    public void setAdrress(String adrress) {
        this.adrress = adrress;
    }

    public long getCp() {
        return cp;
    }

    public void setCp(long cp) {
        this.cp = cp;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address{" +
                "adrress='" + adrress + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", cp=" + cp +
                '}';
    }
}
