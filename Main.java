import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner= new Scanner(System.in);
        System.out.println("введите день: ");
        int day=scanner.nextInt();
        System.out.println("введите месяц: ");
        int month=scanner.nextInt();
        System.out.println("введите год: ");
        int year=scanner.nextInt();
        CreateData date1= new CreateData(day,month,year);
        CreateData date2= new CreateData(15,3,2023);

        System.out.println("дата 1:"+ date1);
        System.out.println("дата 2:" + date2);

        System.out.println(date1.sravn(date2));

        System.out.println("дней с начала года для date1:"+ date1.c_start());
        System.out.println("дней с начала года для date2:"+ date2.c_start());

        System.out.println("дней до конца года для date1:"+ date1.do_end());
        System.out.println("дней до конца года для date2:"+ date2.do_end());

        System.out.println("сколько дней хотите прибавить?");
        int dopDay=scanner.nextInt();
        CreateData new_date=date1.new_date(dopDay);
        System.out.println("новая дата: "+  new_date);

        System.out.println("разница между date1 и date2: "+ date1.razn(date2)+ "дней");
    }
}
