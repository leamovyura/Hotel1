package hotel;

public class Service {
    private String name;
    private String type;
    private double price;

    public Service(String n, String t, double pr) {
        name = n;
        type = t;
        price = pr;
    }

    public void applyDiscount(double percent) {
        price -= price * (percent / 100);
        System.out.println("На послугу \"" + name + "\" застосовано знижку " + percent + "%. Нова ціна: " + price + " грн");
    }

    public String toString() {
        return "Послуга: " + name + " (" + type + "), Ціна: " + price + " грн";
    }
}
