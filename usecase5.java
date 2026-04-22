public class usecase5 {

    // Enum with conversion factors (base unit = FEET)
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

    // Quantity Length Class (immutable)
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

        // Convert to base unit (feet)
        private double toFeet() {
            return unit.toFeet(value);
        }

        // 🔁 Instance conversion method (returns new object)
        public Length convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }
            double valueInFeet = this.toFeet();
            double converted = targetUnit.fromFeet(valueInFeet);
            return new Length(converted, targetUnit);
        }

        // 🔁 Static conversion API
        public static double convert(double value, LengthUnit from, LengthUnit to) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (from == null || to == null) {
                throw new IllegalArgumentException("Units cannot be null");
            }

            double valueInFeet = from.toFeet(value);
            return to.fromFeet(valueInFeet);
        }

        // Equality (same as UC3/UC4)
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        // toString override (for readability)
        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // 🔹 Overloaded demonstration methods

    // Method 1: raw values
    public static void demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to) {
        double result = Length.convert(value, from, to);
        System.out.println("Input: convert(" + value + ", " + from + ", " + to + ") → Output: " + result);
    }

    // Method 2: using object
    public static void demonstrateLengthConversion(Length length, LengthUnit to) {
        Length converted = length.convertTo(to);
        System.out.println("Input: " + length + " → Output: " + converted.value + " " + to);
    }

    // Equality demo
    public static void demonstrateLengthEquality(Length l1, Length l2) {
        System.out.println("Comparing " + l1 + " and " + l2 +
                " → Equal: " + l1.equals(l2));
    }

    // Main method
    public static void main(String[] args) {

        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH);
        demonstrateLengthConversion(3.0, LengthUnit.YARD, LengthUnit.FEET);
        demonstrateLengthConversion(36.0, LengthUnit.INCH, LengthUnit.YARD);
        demonstrateLengthConversion(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH);
        demonstrateLengthConversion(0.0, LengthUnit.FEET, LengthUnit.INCH);

        // Using object method
        Length lengthInYard = new Length(1.0, LengthUnit.YARD);
        demonstrateLengthConversion(lengthInYard, LengthUnit.INCH);

        // Equality check
        demonstrateLengthEquality(
                new Length(12.0, LengthUnit.INCH),
                new Length(1.0, LengthUnit.FEET)
        );
    }
}