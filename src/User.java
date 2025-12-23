import java.util.ArrayList;

public class User
{
    private int userId;
    private String name;
    private ArrayList<LibraryItem> borrowedItems;

    User() {}

    User(int userId, String name)
    {
        this.userId = userId;
        this.name = name;
        this.borrowedItems = new ArrayList<>();
    }

    void setUserId(int userId)
    {
        this.userId = userId;
    }

    int getUserId()
    {
        return this.userId;
    }

    void setName(String name)
    {
        this.name = name;
    }

    String getName()
    {
        return this.name;
    }

    void borrowItem(LibraryItem item)
    {
        try {
            item.borrow();
        } catch (ItemNotAvailableException err) {
            System.out.println(err.getMessage());
        }
        this.borrowedItems.add(item);
    }

    void returnItem(LibraryItem item)
    {
        try {
            item.returnItem();
        } catch (ItemNotBorrowedYetException e) {
            throw new RuntimeException(e);
        }
        this.borrowedItems.remove(item);
    }

    void listBorrowedItems()
    {
        for (LibraryItem item : this.borrowedItems)
        {
            System.out.println("----------");
            item.displayInfo();
            System.out.println("----------");
        }
    }
}
