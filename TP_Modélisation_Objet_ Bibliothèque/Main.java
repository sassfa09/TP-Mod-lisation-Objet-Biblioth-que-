import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
        Isbn isbn=new Isbn("978-2-1234-5670-3");
        Email email=new Email("user@mail.com");

        Book book=new Book(isbn,"Les Misérables","Victor Hugo",1862);
        Member member=new Member(1,"Alice Dupont",email,LocalDate.now());

        Loan loan=new Loan(book,member,LocalDate.now(),LocalDate.now().plusDays(14));

        System.out.println(book);
        System.out.println(member);
        System.out.println(loan);
        System.out.println("Book equals ? "+book.equals(book));
        System.out.println("Loan actif ? "+loan.getStatus().isActive());
        loan.updateStatus(LoanStatus.RETURNED);
        System.out.println("Statut après retour : "+loan.getStatus());

        Library lib=new Library();
        lib.addBook(book); lib.registerMember(member);
        lib.loanBook(book,member);
        System.out.println(lib);
    }
}
