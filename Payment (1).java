package hotel;

public class Payment {
    private String date;
    private double amount;
    private String guestName;
    private String method;

    public Payment(String d, double a, String gName, String m) {
        date = d;
        amount = a;
        guestName = gName;
        method = m;
    }

    public void processPayment() {
        System.out.println("Оплату від " + guestName + " у розмірі " + amount + " грн (" + method + ") проведено.");
    }

    public String toString() {
        return "Платіж: " + guestName + ", " + amount + " грн, Метод: " + method + ", Дата: " + date;
    }
}
