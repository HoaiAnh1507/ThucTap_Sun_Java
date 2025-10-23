public enum Manufacturer {
    Honda, Yamaha, Toyota, Suzuki;

    public static Manufacturer fromString(String s) {
        for (Manufacturer m : values()) {
            if (m.name().equalsIgnoreCase(s.trim())) return m;
        }
        throw new IllegalArgumentException("Manufacturer must be one of: Honda, Yamaha, Toyota, Suzuki");
    }
}

