package com.dubeux.hexagonal.Application.Core.Domain;

public class Address {
    private String street;
    private String city;
    private String state;

    public Address(){

    }

    public Address(String street, String state, String city) {
        this.street = street;
        this.state = state;
        this.city = city;
    }

    public String getStreet() {
        return this.street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
