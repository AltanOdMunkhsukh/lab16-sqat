package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Нэмэлт даалгавар (б): finalPrice/basePrice-ийн шинжүүдийг (property)
 * санамсаргүй оролтоор шалгах жижиг random-search (seed тогтмол = давтагдах).
 */
class TicketPricingPropertyTest {

    private static final int TRIES = 10_000;
    private final TicketPricing tp = new TicketPricing();
    private final Random rnd = new Random(16);

    private int randomAge() {
        return rnd.nextInt(121);
    }

    private int randomGroup() {
        return 1 + rnd.nextInt(30);
    }

    @Test
    void p1PriceIsNeverNegative() {
        for (int i = 0; i < TRIES; i++) {
            int age = randomAge();
            boolean weekend = rnd.nextBoolean();
            int group = randomGroup();
            int price = tp.finalPrice(age, weekend, group);
            assertTrue(price >= 0, "finalPrice(" + age + ", " + weekend + ", " + group + ") = " + price);
        }
    }

    @Test
    void p2GroupDiscountNeverIncreasesPrice() {
        for (int i = 0; i < TRIES; i++) {
            int age = randomAge();
            boolean weekend = rnd.nextBoolean();
            int big = 10 + rnd.nextInt(30);
            assertTrue(tp.finalPrice(age, weekend, big) <= tp.finalPrice(age, weekend, 1),
                "age=" + age + ", weekend=" + weekend + ", group=" + big);
        }
    }

    @Test
    void p3WeekdaySingleEqualsBasePrice() {
        for (int age = 0; age <= 120; age++) {
            assertEquals(tp.basePrice(age), tp.finalPrice(age, false, 1), "age=" + age);
        }
    }

    @Test
    void p4WeekendAddsExactlyTwentyPercent() {
        for (int age = 0; age <= 120; age++) {
            int base = tp.basePrice(age);
            assertEquals(base + base * 20 / 100, tp.finalPrice(age, true, 1), "age=" + age);
        }
    }

    @Test
    void p5BasePriceChangesOnlyAtSpecBoundaries() {
        List<Integer> changes = new ArrayList<>();
        for (int age = 1; age <= 120; age++) {
            if (tp.basePrice(age) != tp.basePrice(age - 1)) {
                changes.add(age);
            }
        }
        assertEquals(List.of(6, 18, 65), changes, "ages where basePrice changes");
    }
}
