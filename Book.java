public class Book {
    String name;
    String autor;
    int str;
    int year;
    public Book()
    {
        this.autor="";
        this.year=0;
        this.name="";
        this.str=0;
    }
    public void set_name(String name)
    {
        this.name=name;
    }

    public void set_autor(String autor)
    {
        this.autor=autor;
    }

    public void set_str(int str)
    {
        if(str>=0)
            this.str=str;
    }

    public void set_year(int year)
    {
        if (year>=0)
            this.year=year;
    }

    public void change_name(String new_name)
    {
        this.name=new_name;
    }

    public void change_autor(String new_autor)
    {
        this.autor=new_autor;
    }

    public void change_str(int new_str)
    {
        if(str>=0)
            this.str=new_str;
    }

    public void change_year(int new_year)
    {
        if (new_year>=0)
            this.year=new_year;
    }

    public void print()
    {
        System.out.println("введите название "+ name);
        System.out.println("введите автора "+ autor);
        System.out.println("введите количество страниц "+ str);
        System.out.println("введите год выпуска "+ year);
    }

    public String getName()
    {
        return name;
    }

    public String getAutor()
    {
        return autor;
    }

    public int getStr()
    {
        return str;
    }

    public int getYear()
    {
        return year;
    }
}
