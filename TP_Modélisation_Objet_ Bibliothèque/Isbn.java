public record Isbn(String value) {
    public Isbn {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ISBN ne peut pas être vide");
        }

        if (!value.matches("[0-9\\-]+")) {
            throw new IllegalArgumentException("Format ISBN invalide : " + value);
        }
    }

    @Override
    public String toString() {
        return "ISBN{" + value + "}";
    }
}
