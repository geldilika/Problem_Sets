public class ingredient{
    private String name;
    private ingredientType type;
    private supplier supplier;
    private double rawWeight;

    public ingredient(String name, ingredientType type, supplier supplier, double rawWeight){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Ingredient type cannot be null.");
        }
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier cannot be null.");
        }
        if (rawWeight <= 0) {
            throw new IllegalArgumentException("Raw weight must be greater than 0.");
        }
        this.name = name;
        this.type = type;
        this.supplier = supplier;
        this.rawWeight = rawWeight;
    }

    public double getCookedWeight(){
        return rawWeight * 0.8;
    }

    public String getName(){
        return name;
    }

    public ingredientType getType(){
        return type;
    }

    public supplier getSupplier(){
        return supplier;
    }

    public double getRawWeight(){
        return rawWeight;
    }
    public String toString() {
        return "Ingredient: " + name + " (" + type + "), Raw weight: " + rawWeight + "g, Cooked weight: " + getCookedWeight() + "g";
    }
}
