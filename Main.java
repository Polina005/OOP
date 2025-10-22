import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
       Book book1= new Book("Война и мир", "Толстой",1225, 1869);
       book1.print();
       System.out.println(" ");
       book1.change_autor("Пушкин");
       book1.print();
       System.out.println(" ");
       LibraryBook book2=new LibraryBook("Преступление и наказание", "Достоевский", 672, 1866, 929488530);
       book2.print();
       System.out.println(" ");
       book2.change_str(800);
       book2.print();
    }
}
