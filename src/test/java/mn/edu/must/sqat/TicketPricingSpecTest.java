package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Спецификацийн (Javadoc) зааг тестүүд — test-design.md-ийн T1-T21.
 * Хүлээгдэх утгууд кодоос биш, спецификациас тооцоологдсон.
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    // T2-T9: насны ангиудын зааг утгууд
    @ParameterizedTest(name = "basePrice({0}) = {1}")
    @CsvSource({
        "0, 0", "5, 0",
        "6, 5000", "17, 5000",
        "18, 10000", "64, 10000",
        "65, 4000", "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age), "basePrice(" + age + ")");
    }

    // T1, T10: хүчингүй нас
    @ParameterizedTest(name = "basePrice({0}) throws")
    @ValueSource(ints = {-1, 121})
    void basePriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));
    }

    // T11-T19: weekend ба groupSize-ийн хослолууд
    @ParameterizedTest(name = "finalPrice({0}, {1}, {2}) = {3}")
    @CsvSource({
        "30, false, 1, 10000",
        "30, true, 1, 12000",
        "30, false, 9, 10000",
        "30, false, 10, 8500",
        "30, true, 9, 12000",
        "30, true, 10, 10200",
        "12, true, 1, 6000",
        "70, true, 1, 4800",
        "3, true, 10, 0"
    })
    void finalPriceCombinations(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize),
            "finalPrice(" + age + ", " + weekend + ", " + groupSize + ")");
    }

    // T20, T21: хүчингүй бүлгийн хэмжээ
    @ParameterizedTest(name = "finalPrice groupSize {0} throws")
    @ValueSource(ints = {0, -1})
    void finalPriceInvalidGroupThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, groupSize));
    }
}
