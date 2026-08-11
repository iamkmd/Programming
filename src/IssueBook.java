public class IssueBook implements Transaction {

    private Book book;
    private Member member;


    public IssueBook(Book book , Member member)
    {
        this.book = book;
        this.member = member;
    }


    @Override
    public void process() {
        if(book.getAvailableCopies() > 0)
        {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            member.getBooksBorrowed().add(book);
            System.out.println("Book issued successfully: " + book.getTitle());
        }
        else
        {
            System.out.println("No copies available for: " + book.getTitle());
        }
    }
}
