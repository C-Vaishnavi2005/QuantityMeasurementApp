public class usecase8 {

    // ✅ Standalone-like enum (top-level inside same file)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(1.0 / 30.48);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        // Convert → base (feet)
        public double convertToBaseUnit(double value) {
            return value * toFeetFactor;
        }

        // Convert ← base (feet)
        public double convertFromBaseUnit(double baseValue) {
            return baseValue / toFeetFactor;
        }
    }

    // ✅ Quantity Length Class
    static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit using enum
        private double toFeet() {
            return unit.convertToBaseUnit(value);
        }

        // ===== Conversion =====
        public Length convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double base = this.toFeet();
            double converted = targetUnit.convertFromBaseUnit(base);
            return new Length(converted, targetUnit);
        }

        // ===== Addition (UC6) =====
        public Length add(Length other) {
            if (other == null) {
                throw new IllegalArgumentException("Other length cannot be null");
            }
            double sum = this.toFeet() + other.toFeet();
            double result = this.unit.convertFromBaseUnit(sum);
            return new Length(result, this.unit);
        }

        // ===== Addition with target (UC7) =====
        public Length add(Length other, LengthUnit targetUnit) {
            if (other == null || targetUnit == null) {
                throw new IllegalArgumentException("Invalid input");
            }
            double sum = this.toFeet() + other.toFeet();
            double result = targetUnit.convertFromBaseUnit(sum);
            return new Length(result, targetUnit);
        }

        // ===== Equality =====
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        // ===== toString =====
        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ✅ Main Method (Demo)
    public static void main(String[] args) {

        System.out.println(
                new Length(1.0, LengthUnit.FEET).convertTo(LengthUnit.INCH)
        );

        System.out.println(
                new Length(1.0, LengthUnit.FEET)
                        .add(new Length(12.0, LengthUnit.INCH), LengthUnit.FEET)
        );

        System.out.println(
                new Length(36.0, LengthUnit.INCH)
                        .equals(new Length(1.0, LengthUnit.YARD))
        );

        System.out.println(
                new Length(1.0, LengthUnit.YARD)
                        .add(new Length(3.0, LengthUnit.FEET), LengthUnit.YARD)
        );
    }
}