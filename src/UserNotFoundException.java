public class UserNotFoundException extends Exception
{
    public UserNotFoundException(String errMessage)
    {
        super(errMessage);
    }
}