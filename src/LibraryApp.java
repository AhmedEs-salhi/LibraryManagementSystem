import java.util.Scanner;

public class LibraryApp
{
    static Scanner in = new Scanner(System.in);
    void displayMenu(){}
    void readBookInfo()
    {
        Book bookItem = new Book();

        System.out.print("Title: ");
        bookItem.setTitle(in.next());
        System.out.print("Author: ");
        System.out.print("Genre: ");
        System.out.print("Pages: ");
    }
    void readMagazineInfo(){}

}