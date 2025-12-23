import java.util.Objects;

public abstract class LibraryItem implements Borrowable
{
    private int id;
    private String title;
    private String author;
    private boolean available;

    LibraryItem()
    {
        this.id = Math.abs(this.hashCode());
        this.title = title;
        this.author = author;
    }

    LibraryItem(String title, String author)
    {
        this.id = Math.abs(this.hashCode());
        this.title = title.toUpperCase();
        this.author = author.toUpperCase();
        this.available = true;
    }

    abstract void displayInfo();

    void setId(int id)
    {
        this.id = id;
    }

    int getId()
    {
        return this.id;
    }

    void setTitle(String title)
    {
        this.title = title;
    }

    String getTitle()
    {
        return this.title;
    }

    void setAuthor(String author)
    {
        this.author = author;
    }

    String getAuthor()
    {
        return this.author;
    }

    public boolean isAvailable()
    {
        return this.available;
    }

    public void setAvailable(boolean status)
    {
        this.available = status;
    }
}
