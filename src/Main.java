//Chatpisit Khamsing 680610743
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        // Part 1: User test
        User john = new User("John", 1954, 2, 18);
        System.out.println(john.getInfo());

        // Part 2: Admin inheritance test
        Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
        System.out.println(nicolas.getInfo());

        // Part 3: Overloaded getInfo tests
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

        LocalDate today = LocalDate.now();
        User birthdayUser = new User("Alice", 2000, today.getMonthValue(), today.getDayOfYear());
        Admin birthdayAdmin = new Admin("Nicolas", 1964, today.getMonthValue(), today.getDayOfMonth());

        System.out.println(birthdayUser.getBirthdayGreeting());
        System.out.println(birthdayAdmin.getBirthdayGreeting());

    }
}
