package hotel;

public class Room {
    private int number;
    private String type;
    private String category;
    private double price;

    public Room(int num, String t, String cat, double pr) {
        number = num;
        type = t;
        category = cat;
        price = pr;
    }

    public void showRoomInfo() {
        System.out.println("Кімната №" + number + ": " + type + " (" + category + "), Ціна: " + price + " грн");
    }

    public String toString() {
        return "Кімната №" + number + " (" + type + ", " + category + "), Ціна: " + price + " грн";
    }
}
