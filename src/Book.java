import java.util.Objects;

public class Book extends LibraryItem
{
    private String genre;
    private int pages;

    Book(){}

    Book(String title, String author, String genre, int pages)
    {
        super(title, author);
        this.genre = genre.toUpperCase();
        this.pages = pages;
        this.setId(Math.abs(this.hashCode()));
    }

    void setGenre(String genre)
    {
        this.genre = genre;
    }

    String getGenre()
    {
        return this.genre;
    }

    void setPages(int pages)
    {
        this.pages = pages;
    }

    int getPages()
    {
        return this.pages;
    }

    @Override
    public String toString()
    {
        return this.getTitle() + " Book #" + this.getId() + (this.isAvailable() ? " Available" : " Borrowed");
    }

    @Override
    void displayInfo()
    {
        System.out.println("Title: " + this.getTitle());
        System.out.println("Author: " + this.getAuthor());
        System.out.println("Genre: " + this.getGenre());
        System.out.println("Pages: " + this.getPages());
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(this.getTitle(), this.getAuthor(), genre, pages);
    }

    public void borrow() throws ItemNotAvailableException
    {
        if (!this.isAvailable())
            throw new ItemNotAvailableException(this + "Book is already borrowed");
        this.setAvailable(false);
    }

    public void returnItem() throws ItemNotBorrowedYetException
    {
        if (this.isAvailable())
            throw new ItemNotBorrowedYetException("Book is not borrowed yet");
        this.setAvailable(true);
    }
}