package hotel;

public class Staff {
    private String name;
    private String position;
    private String schedule;
    private String phone;

    public Staff(String n, String p, String sch, String ph) {
        name = n;
        position = p;
        schedule = sch;
        phone = ph;
    }

    protected void changeSchedule(String newSchedule) {
        schedule = newSchedule;
        System.out.println("Новий графік для " + name + ": " + schedule);
    }

    public String toString() {
        return "Працівник: " + name + ", Посада: " + position + ", Графік: " + schedule + ", Телефон: " + phone;
    }
}
