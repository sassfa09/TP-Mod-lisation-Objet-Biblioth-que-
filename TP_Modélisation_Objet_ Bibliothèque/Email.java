public record Email(String value) {
    public Email {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Email ne peut pas être vide");
        }
        // Validation simple : doit contenir @
        if (!value.matches(".+@.+\\..+")) {
            throw new IllegalArgumentException("Email invalide : " + value);
        }
    }

    @Override
    public String toString() {
        return "Email{" + value + "}";
    }
}
