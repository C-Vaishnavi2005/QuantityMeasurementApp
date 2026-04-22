public class usecase9 {

    public static void main(String[] args) {

        QuantityWeight w1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight w3 = new QuantityWeight(2.20462, WeightUnit.POUND);

        // Equality
        System.out.println("1 kg == 1000 g : " + w1.equals(w2)); // true
        System.out.println("1 kg == 2.20462 lb : " + w1.equals(w3)); // true

        // Conversion
        System.out.println("1 kg in grams: " + w1.convertTo(WeightUnit.GRAM));
        System.out.println("500 g in pounds: " +
                new QuantityWeight(500, WeightUnit.GRAM).convertTo(WeightUnit.POUND));

        // Addition (default unit)
        System.out.println("1 kg + 1000 g: " + w1.add(w2)); // 2 kg

        // Addition (explicit unit)
        System.out.println("1 kg + 1000 g in grams: " + w1.add(w2, WeightUnit.GRAM));

        // More test
        QuantityWeight w4 = new QuantityWeight(500, WeightUnit.GRAM);
        QuantityWeight w5 = new QuantityWeight(0.5, WeightUnit.KILOGRAM);
        System.out.println("500g + 0.5kg: " + w4.add(w5)); // 1000g
    }
}

/* ===================== ENUM ===================== */

enum WeightUnit {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double toKgFactor;

    WeightUnit(double toKgFactor) {
        this.toKgFactor = toKgFactor;
    }

    public double convertToBaseUnit(double value) {
        return value * toKgFactor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / toKgFactor;
    }
}

/* ===================== CLASS ===================== */

class QuantityWeight {

    private static final double EPSILON = 1e-6;

    private final double value;
    private final WeightUnit unit;

    public QuantityWeight(double value, WeightUnit unit) {
        if (unit == null)
            throw new IllegalArgumentException("Unit cannot be null");
        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Invalid value");

        this.value = value;
        this.unit = unit;
    }

    // Convert to another unit
    public QuantityWeight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        double base = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(base);

        return new QuantityWeight(converted, targetUnit);
    }

    // Add (default: this unit)
    public QuantityWeight add(QuantityWeight other) {
        return add(other, this.unit);
    }

    // Add with target unit
    public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
        if (other == null)
            throw new IllegalArgumentException("Other cannot be null");
        if (targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        double base1 = this.unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);

        double sumBase = base1 + base2;
        double result = targetUnit.convertFromBaseUnit(sumBase);

        return new QuantityWeight(result, targetUnit);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        QuantityWeight other = (QuantityWeight) obj;

        double base1 = this.unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);

        return Math.abs(base1 - base2) < EPSILON;
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}