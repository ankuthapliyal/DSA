import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Pro {
    
      public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Birth Year (yyyy): ");
        int year = sc.nextInt();

        System.out.print("Enter Birth Month (mm): ");
        int month = sc.nextInt();

        System.out.print("Enter Birth Day (dd): ");
        int day = sc.nextInt();

        LocalDate birthDate = LocalDate.of(year, month, day);
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        System.out.println("\nAge Details:");
        System.out.println("Years  : " + age.getYears());
        System.out.println("Months : " + age.getMonths());
        System.out.println("Days   : " + age.getDays());

        sc.close();
    }
}
