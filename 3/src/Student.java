import java.time.LocalDate;

public class Student {
    private int id;
    private String lastname;
    private String name;
    private String surname;
    private LocalDate date;
    private String address;
    private String phone;
    private String faculty;
    private int course;
    private String group;

    public Student(int id, String lastname, String name, String surname, LocalDate date, String address, String phone, String faculty, int course, String group) {
        this.id = id;
        this.lastname = lastname;
        this.name = name;
        this.surname = surname;
        this.date = date;
        this.address = address;
        this.phone = phone;
        this.faculty = faculty;
        this.course = course;
        this.group = group;
    }

    public String get_faculty() {
        return faculty;
    }

    public int get_curse() {
        return course;
    }

    public LocalDate get_date() {
        return date;
    }

    public String get_group() {
        return group;
    }

    public void set_faculty(String faculty) {
        this.faculty = faculty;
    }

    public void set_course(int course) {
        this.course = course;
    }

    public void show() {
        System.out.println("----------------------------------");
        System.out.println("Фамилия: " + lastname);
        System.out.println("Имя: " + name);
        System.out.println("Отчество: " + surname);
        System.out.println("Дата рождения: " + date);
        System.out.println("Группа: " + group);
        System.out.println("Факультет: " + faculty);
        System.out.println("Курс: " + course);
    }
}
