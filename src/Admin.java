// 680610743 Chatpisit Khamsing
import java.time.LocalDate;
import java.time.Period;

public class Admin extends User {

    public Admin() {
        super();
    }

    public Admin(String name, int year, int month, int date) {
        super(name, year, month, date);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | User type: admin";
    }

    public String getInfo(boolean full) {
        if (full) {
            return getInfo() + " | " + LocalDate.now();
        }
        return "Name: " + getName();
    }

    public int getAge() {
        if (dob == null) {
            return 0;
        }
        return Period.between(dob, LocalDate.now()).getYears();
    }

    @Override
    public String getBirthdayGreeting() {
        String baseMessage = super.getBirthdayGreeting();
        if (isBirthday()) {
            return baseMessage + " You are " + getAge() + " years old!";
        }
        return baseMessage;
    }
}