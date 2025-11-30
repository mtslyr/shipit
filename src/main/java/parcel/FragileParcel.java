package parcel;

import data.Address;

public class FragileParcel extends Parcel implements Trackable {
    public FragileParcel(String description, double weight, Address address, int sendDay) {
        super(description, weight, address, sendDay);
        deliveryCost = 4;
    }

    @Override
    public void packageItem() {
        additionalPackage();
        super.packageItem();
    }

    private void additionalPackage() {
        System.out.println("Посылка <<%s>> обёрнута в защитную плёнку".formatted(this.description));
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка <<%s>> изменила местоположение на %s".formatted(this.description, newLocation));
    }
}
