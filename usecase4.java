public class usecase4 {

    // Updated Enum
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0); // convert cm → inch → feet

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    // Same Length class (NO CHANGE from UC3)
    static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return unit.toFeet(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
    }

    // Main method for testing
    public static void main(String[] args) {

        System.out.println("Input: Quantity(1.0, YARD) and Quantity(3.0, FEET)");
        System.out.println("Output: Equal (" +
                new Length(1.0, LengthUnit.YARD)
                        .equals(new Length(3.0, LengthUnit.FEET)) + ")");

        System.out.println("Input: Quantity(1.0, YARD) and Quantity(36.0, INCH)");
        System.out.println("Output: Equal (" +
                new Length(1.0, LengthUnit.YARD)
                        .equals(new Length(36.0, LengthUnit.INCH)) + ")");

        System.out.println("Input: Quantity(2.0, YARD) and Quantity(2.0, YARD)");
        System.out.println("Output: Equal (" +
                new Length(2.0, LengthUnit.YARD)
                        .equals(new Length(2.0, LengthUnit.YARD)) + ")");

        System.out.println("Input: Quantity(2.0, CENTIMETER) and Quantity(2.0, CENTIMETER)");
        System.out.println("Output: Equal (" +
                new Length(2.0, LengthUnit.CENTIMETER)
                        .equals(new Length(2.0, LengthUnit.CENTIMETER)) + ")");

        System.out.println("Input: Quantity(1.0, CENTIMETER) and Quantity(0.393701, INCH)");
        System.out.println("Output: Equal (" +
                new Length(1.0, LengthUnit.CENTIMETER)
                        .equals(new Length(0.393701, LengthUnit.INCH)) + ")");
    }
}
