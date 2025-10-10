import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student(1, "Иванов", "Иван", "ИВТ", LocalDate.of(2003, 2, 4), "Минск", "+375254567865", "ИВТ", 4, "ИВТ-41"),
                new Student(2, "Петров", "Пётр", "ФИЛ", LocalDate.of(2004, 6, 15), "Минск", "+375254534565", "КЕП", 3, "КЕП-43"),
                new Student(3, "Сидоров", "Сидор", "ИВТ", LocalDate.of(2002, 11, 20), "Минск", "+375252345865", "ИВТ", 4, "ИВТ-41"),
                new Student(4, "Кузнецов", "Кузьма", "МАТ", LocalDate.of(2001, 3, 10), "Минск", "+375254523456", "КЕП", 3, "КЕП-43"),
                new Student(5, "Смирнова", "Анна", "ФИЛ", LocalDate.of(2005, 8, 5), "Минск", "+37525456875", "КЕП", 2, "КЕП-42"),
                new Student(6, "Орлова", "Ольга", "Ольговна", LocalDate.of(2003, 5, 12), "Минск", "+375254523456", "ИВТ", 4, "ИВТ-41")
        };
        for (Student s : students) {
            s.show();
        }
        System.out.println("-------------Студенты факультета ИВТ-----------------");
        for (Student s : students) {
            if (s.get_faculty().equals("ИВТ")) {
                s.show();
            }
        }
        System.out.println("----------------Студенты после 2002------------------");
        for (Student s : students) {
            if(s.get_date().getYear() > 2002){
                s.show();
            }
        }

        System.out.println("----------------Студенты группы КЕП-43------------------");
        for (Student s : students) {
            if (s.get_group().equals("КЕП-43")) {
                System.out.println(s);
            }
        }
    }
}

