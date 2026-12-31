// 680610743 Chatpisit Khamsing
import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;

    public User() {
        this.name = "Unknown";
        this.dob = LocalDate.now();
    }

    public User(String name, int year, int month, int date) {
        setName(name);
        setDob(year, month, date);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        if (dob == null || dob.isAfter(LocalDate.now())) {
            this.dob = LocalDate.now();
        } else {
            this.dob = dob;
        }
    }

    public void setDob(int year, int month, int date) {
        LocalDate candidate = LocalDate.of(year, month, date);
        if (candidate.isAfter(LocalDate.now())) {
            this.dob = LocalDate.now();
        } else {
            this.dob = candidate;
        }
    }

    public String getInfo() {
        return "Name: " + name + ", DOB: " + dob;
    }

    public boolean isBirthday() {
        if (dob == null) {
            return false;
        }
        LocalDate today = LocalDate.now();
        return today.getMonthValue() == dob.getMonthValue()
                && today.getDayOfMonth() == dob.getDayOfMonth();
    }

    public String getBirthdayGreeting() {
        if (isBirthday()) {
            return "Happy birthday " + name + "!";
        }
        return "It is not " + name + "'s birthday today.";
    }
}