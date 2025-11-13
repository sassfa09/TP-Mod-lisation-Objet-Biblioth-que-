import java.time.LocalDate;
import java.util.Objects;

public class Member {
    private final int id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(int id, String fullName, Email email, LocalDate registrationDate) {
        if (fullName == null || email == null || registrationDate == null)
            throw new IllegalArgumentException("Champs obligatoires");
        this.id = id; this.fullName = fullName; this.email = email; this.registrationDate = registrationDate;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public String toString() {
        return "Member{id=" + id + ", fullName='" + fullName + "', email=" + email + ", registrationDate=" + registrationDate + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member m)) return false;
        return id == m.id;
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
}
