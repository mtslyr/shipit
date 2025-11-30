import data.Address;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import parcel.FragileParcel;
import parcel.PerishableParcel;
import parcel.StandardParcel;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelTest {
    private static final Address ADDRESS = new Address("City", "Street", "20", "10", "11111");
    private static final Double WEIGHT = 10.0;
    private static StandardParcel standard;
    private static FragileParcel fragile;
    private static PerishableParcel perishable;

    @BeforeAll
    public static void beforeAll() {
        standard = new StandardParcel(
                "standard",
                WEIGHT,
                ADDRESS,
                1
        );

        fragile = new FragileParcel(
                "fragile",
                WEIGHT,
                ADDRESS,
                1
        );

        perishable = new PerishableParcel(
                "perishable",
                WEIGHT,
                ADDRESS,
                1,
                5
        );
    }

    @Test
    public void shouldCalculateDeliveryCostWhenStandard() {
        double expectedCost = WEIGHT * 2;
        assertEquals(expectedCost, standard.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateDeliveryCostWhenPerishable() {
        double expectedCost = WEIGHT * 3;
        assertEquals(expectedCost, perishable.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateDeliveryCostWhenFragile() {
        double expectedCost = WEIGHT * 4;
        assertEquals(expectedCost, fragile.calculateDeliveryCost());
    }

    @Test
    public void shouldTurnExpiredToTrueAfterTimeToLive() {
        assertTrue(
                perishable.isExpired(
                        perishable.getSendDay() + perishable.getTimeToLive() + 1
                )
        );
    }

    @Test
    public void shouldLeaveExpiredAtFalseWhenCurrentDayIsTimeToLiveDay() {
        assertFalse(
                perishable.isExpired(
                        perishable.getSendDay() + perishable.getTimeToLive()
                )
        );
    }

    @Test
    public void shouldAddNewParcelToBoxWhenTotalWeightLowerThanMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(100);

        box.addParcel(standard);

        assertEquals(1, box.getParcels().size());
    }

    @Test
    public void shouldRejectParcelWhenTotalWeightIsGreaterThanMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(1);

        box.addParcel(standard);

        assertEquals(0, box.getParcels().size());

    }

}
