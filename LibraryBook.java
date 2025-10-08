public class LibraryBook extends Book {
    String library_code;

    public LibraryBook()
    {
        super();
        this.library_code="";
    }

    public LibraryBook(String name, String autor, int str, int year, String library_code)
    {

        this.library_code=library_code;
    }


}
