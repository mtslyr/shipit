package parcel;

import data.Address;

public class StandardParcel extends Parcel {
    public StandardParcel(String description, double weight, Address address, int sendDay) {
        super(description, weight, address, sendDay);
        deliveryCost = 2;
    }
}
