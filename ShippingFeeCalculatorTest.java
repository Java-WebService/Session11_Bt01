package com.example.logistics;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    @DisplayName("1. Cân nặng <= 1kg, khoảng cách < 10km")
    void testWeightLessThanOneKgAndShortDistance() {
        double fee = calculator.calculateFee(0.8, 5.0);
        assertThat(fee).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("2. Cân nặng > 1kg (số nguyên), khoảng cách từ 10km đến dưới 50km")
    void testIntegerWeightAndMediumDistance() {
        double fee = calculator.calculateFee(3.0, 30.0);
        assertThat(fee).isEqualTo(170000.0);
    }

    @Test
    @DisplayName("3. Cân nặng số lẻ, khoảng cách >= 50km")
    void testDecimalWeightAndLongDistance() {
        double fee = calculator.calculateFee(2.3, 60.0);
        assertThat(fee).isEqualTo(310000.0);
    }

    @Test
    @DisplayName("4. Kiểm thử tại các điểm biên 10km và 50km")
    void testBoundaryDistances() {
        double feeAt10km = calculator.calculateFee(1.0, 10.0);
        assertThat(feeAt10km).isEqualTo(50000.0);

        double feeAt50km = calculator.calculateFee(1.0, 50.0);
        assertThat(feeAt50km).isEqualTo(250000.0);
    }

    @Test
    @DisplayName("5. Đầu vào không hợp lệ")
    void testInvalidInputsThrowException() {
        assertThatThrownBy(() -> calculator.calculateFee(1.5, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(-2.0, 20.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Weight and distance must be positive");
    }
}