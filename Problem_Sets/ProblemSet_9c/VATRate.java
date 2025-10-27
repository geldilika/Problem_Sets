package ProblemSet_9c;

public enum VATRate {
    ZERO,
    LOW,
    STANDARD;

    public int getRate() {
        switch (this) {
            case ZERO:
                return 0;  // 0% VAT rate
            case LOW:
                return 5;  // 5% VAT rate
            case STANDARD:
                return 20; // 20% VAT rate
            default:
                throw new IllegalStateException("Unexpected value: " + this);
        }
    }
}
