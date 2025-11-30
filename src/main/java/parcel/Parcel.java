package parcel;

import data.Address;
public abstract class Parcel {
    protected String description;
    protected double weight;
    protected Address address;

    protected int sendDay;

    protected Integer deliveryCost;

    public Parcel(String description, double weight, Address address, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.address = address;
        this.sendDay = sendDay;
    }

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }

    public Address getAddress() {
        return address;
    }

    public int getSendDay() {
        return sendDay;
    }

    public void packageItem() {
        System.out.println("Посылка <<%s>> упакована".formatted(this.description));
    }

    public void deliver() {
        System.out.println("Посылка <<%s>> доставлена по адресу %s".formatted(this.description, this.address));
    }

    public Double calculateDeliveryCost() {
        return this.weight * this.deliveryCost;
    }

    @Override
    public String toString() {
        return "Parcel{" +
                "description='" + description + '\'' +
                ", weight=" + weight +
                ", address=" + address +
                ", sendDay=" + sendDay +
                '}';
    }
}
