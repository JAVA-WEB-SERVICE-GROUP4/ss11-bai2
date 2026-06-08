package com.example.logistics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void shouldCalculateFee_WhenWeightLessThanOrEqualOneKg_AndDistanceLessThanTenKm() {
        double fee = calculator.calculateFee(1.0, 9.0);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFee_WhenWeightIsIntegerGreaterThanOne_AndDistanceBetweenTenAndFiftyKm() {
        double fee = calculator.calculateFee(3.0, 20.0);

        // Weight fee: 50.000 + ceil(3 - 1) * 10.000 = 70.000
        // Distance fee: 20 * 5.000 = 100.000
        // Total = 170.000
        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldCalculateFee_WhenWeightIsDecimal_OnePointFiveKg_AndDistanceGreaterThanFiftyKm() {
        double fee = calculator.calculateFee(1.5, 60.0);

        // Weight fee: 50.000 + ceil(1.5 - 1) * 10.000 = 60.000
        // Distance fee: 60 * 4.000 = 240.000
        // Total = 300.000
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void shouldCalculateFee_WhenWeightIsDecimal_TwoPointThreeKg_AndDistanceGreaterThanFiftyKm() {
        double fee = calculator.calculateFee(2.3, 60.0);

        // Weight fee: 50.000 + ceil(2.3 - 1) * 10.000 = 70.000
        // Distance fee: 60 * 4.000 = 240.000
        // Total = 310.000
        assertThat(fee).isEqualTo(310000);
    }

    @Test
    void shouldCalculateFee_WhenDistanceExactlyTenKm() {
        double fee = calculator.calculateFee(1.0, 10.0);

        // Weight fee: 50.000
        // Distance fee: 10 * 5.000 = 50.000
        // Total = 100.000
        assertThat(fee).isEqualTo(100000);
    }

    @Test
    void shouldCalculateFee_WhenDistanceExactlyFiftyKm() {
        double fee = calculator.calculateFee(1.0, 50.0);

        // Weight fee: 50.000
        // Distance fee: 50 * 4.000 = 200.000
        // Total = 250.000
        assertThat(fee).isEqualTo(250000);
    }

    @Test
    void shouldCalculateFee_WhenDistanceIsFortyNineKm() {
        double fee = calculator.calculateFee(1.0, 49.0);

        // Weight fee: 50.000
        // Distance fee: 49 * 5.000 = 245.000
        // Total = 295.000
        assertThat(fee).isEqualTo(295000);
    }

    @org.testng.annotations.Test
    void shouldThrowException_WhenWeightIsInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowException_WhenDistanceIsInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowException_WhenWeightAndDistanceAreNegative() {
        assertThatThrownBy(() -> calculator.calculateFee(-1, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}