import java.util.List;

public abstract class Person {
    public String name;
    public int age;
    public String contactNumber;

    public abstract void getRole();

}

class Member extends Person
{
    public int memberId;
    public List<Book> booksBorrowed;
    private int daysdue;

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public List<Book> getBooksBorrowed() {
        return booksBorrowed;
    }

    public void setBooksBorrowed(List<Book> booksBorrowed) {
        this.booksBorrowed = booksBorrowed;
    }

    public int getDaysdue()
    {
        return daysdue;
    }

    public void setDaysdue(int daysdue)
    {
        this.daysdue = daysdue;
    }




    @Override
    public void getRole()
    {
        System.out.println("I am Library member");
    }

    public double calculateFine(int daysdue)
    {
        if(daysdue <= 0)
        {
            return 0.0;
        }
        return daysdue * 5.0;
    }

}

class PremiumMember extends Member{

    @Override
    public double calculateFine(int daysdue)
    {
        if(getDaysdue() <= 0)
        {
            return 0.0;
        }

        return getDaysdue() * 2.0;
    }
}



class Librarian extends Person
{
    public int employeeId;
    public String salary;

    @Override
    public void getRole()
    {
        System.out.println("I am Librarian managing the Library");
    }
}
