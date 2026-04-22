public class usecase6 {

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

        private double toFeet() {
            return unit.toFeet(value);
        }

        // ✅ UC6: ADD METHOD (instance version)
        public Length add(Length other) {
            if (other == null) {
                throw new IllegalArgumentException("Other length cannot be null");
            }

            double sumInFeet = this.toFeet() + other.toFeet();

            // result in unit of first operand (this.unit)
            double resultValue = this.unit.fromFeet(sumInFeet);

            return new Length(resultValue, this.unit);
        }

        // ✅ Overloaded static version
        public static Length add(Length l1, Length l2) {
            if (l1 == null || l2 == null) {
                throw new IllegalArgumentException("Lengths cannot be null");
            }
            return l1.add(l2);
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
    }

    // Demo
    public static void main(String[] args) {

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.FEET),
                        new Length(2.0, LengthUnit.FEET)
                )
        );

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.FEET),
                        new Length(12.0, LengthUnit.INCH)
                )
        );

        System.out.println(
                Length.add(
                        new Length(12.0, LengthUnit.INCH),
                        new Length(1.0, LengthUnit.FEET)
                )
        );

        System.out.println(
                Length.add(
                        new Length(1.0, LengthUnit.YARD),
                        new Length(3.0, LengthUnit.FEET)
                )
        );

        System.out.println(
                Length.add(
                        new Length(2.54, LengthUnit.CENTIMETER),
                        new Length(1.0, LengthUnit.INCH)
                )
        );
    }
}