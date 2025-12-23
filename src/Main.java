import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner integerInput = new Scanner(System.in);
        Scanner stringInput = new Scanner(System.in);

        Library lib = new Library();
        int userInput;
        String title, author, genre;
        int pages;

        while (true) {
            System.out.println("======= MENU =======");
            System.out.println("1 > Add item to the library");
            System.out.println("2 > Search for an item ");
            System.out.println("3 > List all items");
            System.out.println("4 > Borrow Item");
            System.out.println("5 > Return Item");
            System.out.println("0 > Exit");
            do {
                System.out.print("Enter your choice: ");
                userInput = integerInput.nextInt();
            } while (userInput > 5 || userInput < 0);

            switch (userInput) {
                case 1: {
                    do {
                        System.out.println("    1 >> Book");
                        System.out.println("    2 >> Magazine");
                        userInput = integerInput.nextInt();
                    } while (userInput > 2 || userInput <= 0);

                    if (userInput == 1) {
                        Book bookItem;

                        System.out.print("Title: ");
                        title = stringInput.nextLine();
                        System.out.print("Author: ");
                        author = stringInput.nextLine();
                        System.out.print("Genre: ");
                        genre = stringInput.nextLine();
                        System.out.print("Pages: ");
                        pages = integerInput.nextInt();

                        bookItem = new Book(title, author, genre, pages);
                        lib.addItem(bookItem);
                    } else {
                        Magazine magazineItem;

                        System.out.print("Title: ");
                        title = stringInput.nextLine();
                        System.out.print("Author: ");
                        author = stringInput.nextLine();

                        magazineItem = new Magazine(title, author);
                        lib.addItem(magazineItem);
                    }
                    break;
                }
                case 2: {
                    System.out.print("Enter the title of the item: ");
                    title = stringInput.nextLine();
                    System.out.print("Enter the author of the item: ");
                    author = stringInput.nextLine();
                    try {
                        LibraryItem libItem = lib.findItemByTitleAndAuthor(title, author);

                        System.out.println("Item Found");
                        System.out.println(libItem);
                    } catch (ItemNotFoundException | LibraryIsEmptyException err) {
                        System.out.println(err.getMessage());
                    }
                    break;
                }
                case 3: {
                    lib.displayAllItems();
                    break;
                }
                case 4: {
                    System.out.print("Enter the title of the item: ");
                    title = stringInput.nextLine();
                    System.out.print("Enter the author of the item: ");
                    author = stringInput.nextLine();
                    try {
                        LibraryItem libItem = lib.findItemByTitleAndAuthor(title, author);
                        libItem.borrow();
                        System.out.println("Item Borrowed Successfully");
                    } catch (LibraryIsEmptyException | ItemNotFoundException | ItemNotAvailableException err) {
                        System.out.println(err.getMessage());
                    }
                    break;
                }
                case 5: {
                    System.out.print("Enter the title of the item: ");
                    title = stringInput.nextLine();
                    System.out.print("Enter the author of the item: ");
                    author = stringInput.nextLine();

                    try {
                        LibraryItem libItem = lib.findItemByTitleAndAuthor(title, author);
                        libItem.returnItem();
                        System.out.println("Item returned Successfully");
                    } catch (LibraryIsEmptyException | ItemNotBorrowedYetException | ItemNotFoundException err) {
                        System.out.println(err.getMessage());
                    }
                    break;
                }
                case 0: {
                    System.out.println("Thanks for visiting the Library Management System");
                    System.exit(1);
                    break;
                }
            }
        }
    }
}