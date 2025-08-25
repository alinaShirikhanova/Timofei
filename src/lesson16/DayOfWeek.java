package lesson16;

public class DayOfWeek {
    final String name;
    public static final DayOfWeek MONDAY = new DayOfWeek("Понедельник");
    public static final DayOfWeek THURSDAY = new DayOfWeek("Вторник");
    public static final DayOfWeek WEDNESDAY = new DayOfWeek("Среда");
    public static final DayOfWeek SATURDAY = new DayOfWeek("Четверг");

    private DayOfWeek(String name) {
        this.name = name;
    }
}
