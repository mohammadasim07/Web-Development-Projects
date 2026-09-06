import java.util.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.Period;

public class abs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = "12/04/2004";
        String b = "01/07/2026";

        DateTimeFormatter k = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate l = LocalDate.parse(a, k);
        LocalDate m = LocalDate.parse(b, k);
        Period v = Period.between(l,m);

        System.out.println(v.getYears());
        System.out.println(v.getMonths());
        System.out.println(v.getDays());

                System.out.println(m.getDayOfWeek());

        
    }
}