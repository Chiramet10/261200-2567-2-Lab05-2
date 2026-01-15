import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // ดึงวันที่ปัจจุบันมาเพื่อใช้ทดสอบให้เงื่อนไข isBirthday() เป็นจริง
        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();

        // ทดสอบ User: John (สมมติว่าวันนี้เป็นวันเกิด John)
        User john = new User("John", 1954, currentMonth, currentDay);
        john.displayHappyBirthday(); // Output: Happy birthday John!

        // ทดสอบ Admin: Nicolas (สมมติว่าวันนี้เป็นวันเกิด Nicolas)
        Admin nicolas = new Admin("Nicolas", 1964, currentMonth, currentDay);
        nicolas.displayHappyBirthday(); // Output: Happy birthday Nicolas! You are [อายุ]!

        System.out.println("--- Information ---");
        nicolas.displayinfo(true);
    }
}