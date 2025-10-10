import java.time.LocalDate;

public class Person {
    public static void main(String[] args) {

        Person p1 = new Person("Leks", "IT", LocalDate.of(2003, 10, 11));
        Person p2 = new Person("Fell", "Web");
        Person p3 = new Person();

        System.out.println("---------------All students---------------");
        p1.show();
        p2.show();
        p3.show();
        System.out.println();

        System.out.println("---------------Person 1 name---------------");
        p1.receivePerson(p1.name);
        System.out.println();

        System.out.println("---------------Person 2 name and date---------------");
        p2.receivePerson(p2.name, LocalDate.of(2002, 12, 20));
        System.out.println();

        System.out.println("---------------Person 3 stady---------------");
        System.out.println(p3.getPerson());
        System.out.println();

        System.out.println("---------------Person 1 send message peson 2 and 3---------------");
        p1.sendMessage(p1.name, p2, p3);
    }

    private String name;
    private String study;
    private LocalDate date;
    {
        name = "No name";
        study = "No study";
        date = LocalDate.of(1900, 1, 1);
    }

    public Person(String name, String study, LocalDate date) {
        this(name, study);
        this.date = date;
    }

    public Person() {
        this.name = "No name";
        this.study = "No study";
        this.date = LocalDate.of(1900, 1, 1);
    }

    public Person(String name, String study) {
        this.name = name;
        this.study = study;
        this.date = LocalDate.of(1900, 1, 1);
    }

    public void receivePerson(String name) {
        System.out.println("Student: " + name);
    }

    public String getPerson() {
        return study;
    }

    public void receivePerson(String name, LocalDate date) {
        System.out.println("Student: " + name + " date: " + date);
    }


    public void sendMessage(String senderName, Person... recipients) {
        System.out.println("Message send: " + senderName);
        for (Person p : recipients) {
            System.out.println("Givers: " + p.name + " study: " + p.study);
        }
    }

    public void show() {
        System.out.println("Name: " + name + " study: " + study + " date: " + date);
        System.out.println("-----------------------------");
    }
}
