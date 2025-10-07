public class CreateData {
    int day;
    int month;
    int year;

    public CreateData(int day, int month, int year)
    {
        if(day>0 && day<=HowDay(month))
             this.day=day;
        else if( month<13 && month>0)
            throw new
                IllegalArgumentException("Некорректная день для этого месяца");
        else
            throw new
                    IllegalArgumentException("Некорректный месяц");
        if (month>0 && month<13)
              this.month=month;
        else throw new
                IllegalArgumentException("Некорректный месяц");
        if(year>0)
            this.year=year;
        else throw new
                IllegalArgumentException("Некорректный год");
    }

    int HowDay(int month)
    {
        if(month==1 || month==3 || month==5 || month==7 || month==8 || month==10 || month==12)
            return 31;
        else if(month==4 || month==6 || month==9 || month==11)
            return 30;
        else if( month==2)
            return 28;
        else return 0;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public String sravn(CreateData other)
    {
        if(this.year>other.year)
            return "первая дата позже второй";
        else if( this.year<other.year)
            return "вторая дата позже первой";
        else if( this.month>other.month)
            return "первая дата позже второй";
        else if( this.month<other.month)
            return "вторая дата позже первой";
        else if( this.day> other.day)
            return "первая дата позже второй";
        else if( this.day< other.day)
            return "вторая дата позже первой";
        else return "одинаковые даты";
    }

    public int srav(CreateData other)
    {
        if(this.year>other.year)
            return 1;
        else if( this.year<other.year)
            return 0;
        else if( this.month>other.month)
            return 1;
        else if( this.month<other.month)
            return 0;
        else if( this.day> other.day)
            return 1;
        else if( this.day< other.day)
            return 0;
        else return 2;
    }

    public int c_start()
    {
        int k=0;
        for( int i=1; i<this.month; i++)
            k+=HowDay(i);
        k+=this.day;
        return k;
    }

    public int do_end()
    {
        return 365-c_start();
    }

    public CreateData new_date(int n) {
        int new_day = this.day;
        int new_month = this.month;
        int new_year = this.year;

        for (int i = 0; i < n; i++) {
            new_day++;
            int daysInMonth = HowDay(new_month);

            if (new_day > daysInMonth) {
                new_day = 1;
                new_month++;

                if (new_month > 12) {
                    new_month = 1;
                    new_year++;
                }
            }
        }

        return new CreateData(new_day, new_month, new_year);
    }


    public int razn(CreateData other)
    {
        int k=0;
        if(this.srav(other)==2)
            return 0;
        else if(this.srav(other)==1)
        {
            while(this.year!=other.year)
                k+=other.do_end();
            k+=Math.abs(other.c_start()-this.c_start());
        }
        else
        {
            while(this.year!=other.year)
                k+=this.do_end();
            k+=Math.abs(other.c_start()-this.c_start());
        }
        return k;
    }
    @Override
    public String toString()
    {
        return day+ "." + month+ "."+ year;
    }
}
