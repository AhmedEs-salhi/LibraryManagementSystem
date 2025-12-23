import java.util.Objects;

public class Magazine extends LibraryItem implements Borrowable
{
    Magazine(String title, String author)
    {
        super(title, author);
        this.setId(Math.abs(this.hashCode()));
    }

    @Override
    void displayInfo()
    {
        System.out.println("Magazine #" + this.getId());
        System.out.println("Title: " + this.getTitle());
        System.out.println("Author: " + this.getAuthor());
    }

    @Override
    public String toString()
    {
        return this.getTitle() + " Magazin #" + this.getId() + (this.isAvailable() ? " Available" : " Borrowed");
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(this.getTitle(), this.getAuthor());
    }

    public void borrow() throws ItemNotAvailableException
    {
        if (!this.isAvailable())
            throw new ItemNotAvailableException(this + " is already borrowed");
        this.setAvailable(false);
    }

    public void returnItem() throws ItemNotBorrowedYetException
    {
        if (this.isAvailable())
            throw new ItemNotBorrowedYetException("Book is not borrowed yet");
        this.setAvailable(true);
    }
}