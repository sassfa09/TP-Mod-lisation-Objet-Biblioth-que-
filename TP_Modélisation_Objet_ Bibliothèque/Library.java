import java.util.*;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("Livre invalide");
        books.add(book);
    }

    public void registerMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Membre invalide");
        members.add(member);
    }

    public Loan loanBook(Book book, Member member) {
        if (!books.contains(book)) throw new IllegalArgumentException("Livre non trouvé");
        if (!members.contains(member)) throw new IllegalArgumentException("Membre non trouvé");

        Loan loan = new Loan(book, member, java.time.LocalDate.now(), java.time.LocalDate.now().plusWeeks(2));
        loans.add(loan);
        return loan;
    }

    public List<Loan> getCurrentLoans() {
        return Collections.unmodifiableList(
                loans.stream().filter(l -> l.getStatus().isActive()).toList()
        );
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }

    @Override
    public String toString() {
        return "Library{" +
                "books=" + books.size() +
                ", members=" + members.size() +
                ", loans=" + loans.size() +
                '}';
    }
}
