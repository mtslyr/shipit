package parcel;

import data.Address;

public class PerishableParcel extends Parcel {
    private final int timeToLive;
    private boolean isExpired;

    public PerishableParcel(String description,
                            double weight,
                            Address address,
                            int sendDay,
                            int timeToLive) {
        super(description, weight, address, sendDay);
        this.timeToLive = timeToLive;
        this.isExpired = false;
        this.deliveryCost = 3;
    }

    public int getTimeToLive() {
        return this.timeToLive;
    }

    public boolean isExpired(int currentDay) {
        return this.sendDay + this.timeToLive < currentDay;
    }

    public void setExpired(boolean expired) {
        isExpired = expired;
    }
}
