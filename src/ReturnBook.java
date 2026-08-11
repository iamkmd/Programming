public class ReturnBook implements Transaction
{

    private Book book;
    private Member member;
    private int daysLate;

    public ReturnBook(Book book , Member member , int daysLate)
    {
        this.book = book;
        this.member = member;
        this.daysLate =daysLate;
    }



    @Override
    public void process() {

          if(member.getBooksBorrowed().remove(book))
          {
              book.setAvailableCopies(book.getAvailableCopies() + 1);
              System.out.println("Book returned Successfully: " + book.getTitle());

              if(daysLate > 0)
              {
                  double fine = member.calculateFine(daysLate);
                  System.out.println("Late fee assessed: $" +fine);
              }
              else
              {
                  System.out.println("Returned on time. no fine.");
              }
          }else
          {
              System.out.println("Error: This member didn't borrow " + book.getTitle());
          }
    }
}
