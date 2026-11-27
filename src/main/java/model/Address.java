package model;

public class Address {
    private int houseNo;
    private String street;
    private String city;
    private int pincode;

    public Address( int houseNo,String street,String city,int pincode ) {
        this.city = city;
        this.houseNo = houseNo;
        this.pincode = pincode;
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public int getHouseNo() {
        return houseNo;
    }

    public int getPincode() {
        return pincode;
    }

    public String getStreet() {
        return street;
    }
}

