import parcel.Parcel;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private List<T> parcels;
    private final Integer MAX_WEIGHT;

    public ParcelBox(List<T> parcels, Integer maxWeight) {
        this.parcels = parcels;
        this.MAX_WEIGHT = maxWeight;
    }

    public ParcelBox(Integer maxWeight) {
        parcels = new ArrayList<>();
        this.MAX_WEIGHT = maxWeight;
    }

    public void addParcel(T parcel) {
        if (isOverloadedWith(parcel.getWeight())) {
            System.out.println("Коробка перегружена");
            return;
        }
        parcels.add(parcel);
    }

    private boolean isOverloadedWith(double additionalWeight) {
        return this.parcels.stream().mapToDouble(Parcel::getWeight).sum() + additionalWeight > MAX_WEIGHT;
    }

    public List<T> getParcels() {
        return List.copyOf(this.parcels);
    }
}
