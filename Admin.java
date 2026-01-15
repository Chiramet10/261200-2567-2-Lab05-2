import java.time.LocalDate;

public class Admin extends User {
    public Admin() {
        super();
    }

    public Admin(String name, int year, int month, int day) {
        super(name, year, month, day);
    }

    @Override
    public void displayHappyBirthday() {
        if (isBirthday()) {
            int age = LocalDate.now().getYear() - dob.getYear();
            System.out.println("Happy birthday " + this.name + "! You are " + age + "!");
        }
    }
    public void displayinfo() {
        super.displayinfo();
        System.out.println("User type: admin.");
    }
    public void displayinfo(boolean full) {
        if (full) {
            this.displayinfo();
            System.out.println("Today's date: " + LocalDate.now());
        } else {
            System.out.println("Name: " + name);
        }
    }
}