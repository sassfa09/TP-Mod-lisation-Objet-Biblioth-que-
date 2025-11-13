import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null) {
            throw new IllegalArgumentException("Aucun champ ne doit être nul.");
        }
        if (dueDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("La date d'échéance ne peut pas être avant la date d'emprunt.");
        }

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public boolean isLate() {
        return status == LoanStatus.ONGOING && LocalDate.now().isAfter(dueDate);
    }

    public void updateStatus(LoanStatus newStatus) {
        if (!status.canTransitionTo(newStatus)) {
            throw new IllegalStateException("Transition de statut invalide : " + status + " -> " + newStatus);
        }
        this.status = newStatus;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LoanStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "book=" + book.getTitle() +
                ", member=" + member.getFullName() +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan loan = (Loan) o;
        return Objects.equals(book, loan.book) &&
                Objects.equals(member, loan.member) &&
                Objects.equals(loanDate, loan.loanDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book, member, loanDate);
    }
}
