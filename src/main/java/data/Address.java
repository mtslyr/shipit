package data;

public class Address {
    String city;
    String street;
    String house;
    String roomNumber;

    String index;

    public Address(String city, String street, String house, String roomNumber, String index) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.roomNumber = roomNumber;
        this.index = index;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", street='" + street + '\'' +
                ", house='" + house + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                ", index='" + index + '\'' +
                '}';
    }
}
