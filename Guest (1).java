package hotel;

public class Guest {
    private String firstName;
    private String lastName;
    private String passportId;
    private String phone;
    private String email;

    public Guest(String fn, String ln, String pid, String ph, String em) {
        firstName = fn;
        lastName = ln;
        passportId = pid;
        phone = ph;
        email = em;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void updateContact(String newPhone, String newEmail) {
        phone = newPhone;
        email = newEmail;
        System.out.println("Контактну інформацію оновлено для " + getFullName());
    }

    public String toString() {
        return "Гість: " + firstName + " " + lastName + ", Паспорт: " + passportId +
                ", Телефон: " + phone + ", Email: " + email;
    }
}
