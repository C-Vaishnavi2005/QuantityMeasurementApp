public class usecase7 {

    // Enum for units (base unit = FEET)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeetFactor;
        }
    }

    // Quantity Length Class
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

        // Convert to base unit
        private double toFeet() {
            return unit.toFeet(value);
        }

        // ===== UC5: Conversion =====
        public Length convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double feet = this.toFeet();
            double converted = targetUnit.fromFeet(feet);
            return new Length(converted, targetUnit);
        }

        // ===== UC6: Addition (default → first operand unit) =====
        public Length add(Length other) {
            if (other == null) {
                throw new IllegalArgumentException("Other length cannot be null");
            }
            double sumFeet = this.toFeet() + other.toFeet();
            double result = this.unit.fromFeet(sumFeet);
            return new Length(result, this.unit);
        }

        // ===== UC7: Addition with explicit target unit =====
        public Length add(Length other, LengthUnit targetUnit) {
            if (other == null) {
                throw new IllegalArgumentException("Other length cannot be null");
            }
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }

            double sumFeet = this.toFeet() + other.toFeet();
            double result = targetUnit.fromFeet(sumFeet);

            return new Length(result, targetUnit);
        }

        // Static version (optional API)
        public static Length add(Length l1, Length l2, LengthUnit targetUnit) {
            if (l1 == null || l2 == null) {
                throw new IllegalArgumentException("Lengths cannot be null");
            }
            return l1.add(l2, targetUnit);
        }

        // Equality (UC3+)
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        // toString
        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ===== Main Method (Demo) =====
    public static void main(String[] args) {

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.FEET),
                        new Length(12.0, LengthUnit.INCH),
                        LengthUnit.FEET
                )
        );

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.FEET),
                        new Length(12.0, LengthUnit.INCH),
                        LengthUnit.INCH
                )
        );

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.FEET),
                        new Length(12.0, LengthUnit.INCH),
                        LengthUnit.YARD
                )
        );

        System.out.println(
                Length.add(
                        new Length(2.54, LengthUnit.CENTIMETER),
                        new Length(1.0, LengthUnit.INCH),
                        LengthUnit.CENTIMETER
                )
        );
    }
}