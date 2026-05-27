package org.example.session11_b1.logistics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class ShippingFeeCalculatorTest {
    private ShippingFeeCalculator shippingFeeCalculator;
    @BeforeEach
    public void setUp() {
        shippingFeeCalculator = new ShippingFeeCalculator();
    }
    @Test
    public void shouldCalculateFeeForWeightLessThanOrEqualOneKgAndDistanceLessThanTenKm() {
        assertThat(shippingFeeCalculator.calculateShippingFee(1,5)).isEqualTo(50000);
    }
    @Test
    public void shouldCalculateFeeIntegerWeightAndDistanceLessThanTenKm() {
        assertThat(shippingFeeCalculator.calculateShippingFee(3,20)).isEqualTo(70000);
    }
    @Test
    public void shouldCalculateFeeDecimalWeightAndDistanceLessThanTenKm() {
        assertThat(shippingFeeCalculator.calculateShippingFee(1.5,60)).isEqualTo(70000);
    }
    @Test
    void shouldCalculateFeeAtDistanceTenKm() {
        assertThat(shippingFeeCalculator.calculateShippingFee(1, 10)).isEqualTo(100000);
    }
    @Test
    void shouldCalculateFeeAtDistanceFiftyKm() {
        assertThat(shippingFeeCalculator.calculateShippingFee(1, 50)).isEqualTo(250000);
    }
    @Test
    void shouldThrowExceptionForInvalidInput() {
        assertThatThrownBy(() -> shippingFeeCalculator.calculateShippingFee(0, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> shippingFeeCalculator.calculateShippingFee(1, 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
