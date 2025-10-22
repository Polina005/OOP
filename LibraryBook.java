public class LibraryBook extends Book {
    private int library_code;

    public LibraryBook(String name, String autor, int str, int year, int library_code)
    {
        super(name, autor, str, year);
        this.library_code=library_code;
    }

    public void perenaz(int newCode)
    {
        this.library_code=newCode;
    }

    @Override
    public void print() {
        super.print();
    System.out.println("библиотечный код "+ library_code);
    }

    public int getLibrary_code() {
        return library_code;
    }

    public void setLibrary_code(int library_code) {
        this.library_code = library_code;
    }
}