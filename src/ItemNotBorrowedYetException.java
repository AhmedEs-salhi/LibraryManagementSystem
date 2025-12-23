public class ItemNotBorrowedYetException extends Exception {
    ItemNotBorrowedYetException(String errMessage)
    {
        super(errMessage);
    }
}