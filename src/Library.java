import java.util.ArrayList;
import java.util.Objects;

public class Library {
    private ArrayList<LibraryItem> items;

    Library()
    {
        this.items = new ArrayList<>();

        items.add(new Book("Ugly Love", "Coleen Hoover", "Romance Novel", 310));
        items.add(new Book("November 9", "Coleen Hoover", "Romance Novel", 320));
        items.add(new Book("Clean Code", "Robert C.Martin", "Educational Programming", 520));
        items.add(new Book("Start With Why", "Simon Sink", "Productivity", 310));
        items.add(new Magazine("Time", "New York Time"));
        items.add(new Magazine("Forbes", "Forbes"));
    }

    Library (ArrayList<LibraryItem> items, ArrayList<User> users)
    {
        this.items = items;
    }

    public void addItem(LibraryItem item)
    {
        items.add(item);
    }

    public LibraryItem findItemById(int id) throws LibraryIsEmptyException, ItemNotFoundException
    {
        if (this.items.isEmpty())
            throw new LibraryIsEmptyException("Library is empty");

        for (LibraryItem item : items)
        {
            if (item.getId() == id)
                return item;
        }
        throw new ItemNotFoundException("Item not found");
    }

    public LibraryItem findItemByTitleAndAuthor(String title, String author) throws ItemNotFoundException, LibraryIsEmptyException
    {
        int currentItemHashCode = 0;
        if (this.items.isEmpty())
            throw new LibraryIsEmptyException("Library is empty");
        for (LibraryItem item : this.items)
        {
            if (item instanceof Book)
            {
                currentItemHashCode = Math.abs(Objects.hash(
                        title.toUpperCase(),
                        author.toUpperCase(),
                        ((Book)item).getGenre(),
                        ((Book)item).getPages()
                ));
            }
            else
            {
                currentItemHashCode = Math.abs(Objects.hash(
                        title.toUpperCase(),
                        author.toUpperCase()
                ));
            }

            if (item.getTitle().equals(title.toUpperCase()) && item.getId() == currentItemHashCode)
                return item;
        }
        throw new ItemNotFoundException("No item called " + title + " has been found");
    }

    public void displayAllItems()
    {
        System.out.println("---- Library Items ----");
        for (LibraryItem item : this.items)
        {
            System.out.println(item);
        }
        System.out.println("----------------------");
    }
}