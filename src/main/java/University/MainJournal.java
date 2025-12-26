package University;

import java.util.Scanner;

public class MainJournal {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в электронный дневник студента!");
        Scanner scanner = new Scanner(System.in);
        Student student = new Student("Муслимов Риф", "11-503");

        Teacher teacher1 = new Teacher("Зубкова Светлана К.");
        Object object1 = new Object("Алгебра и геометрия", teacher1);
        Statement statement1 = new Statement(object1, student);

        Teacher teacher2 = new Teacher("Даутова Дина Н.");
        Object object2 = new Object("Математический Анализ", teacher2);
        Statement statement2 = new Statement(object2, student);

        Teacher teacher3 = new Teacher("Салимов Фарид И.");
        Object object3 = new Object("Дискретная математика", teacher3);
        Statement statement3 = new Statement(object3, student);

        Teacher teacher4 = new Teacher("Еникеев Камиль Ш.");
        Object object4 = new Object("Информатика и программирование", teacher4);
        Statement statement4 = new Statement(object4, student);

        Teacher teacher5 = new Teacher("Элембаев Александр В.");
        Object object5 = new Object("Основы российской государственности", teacher5);
        Statement statement5 = new Statement(object5, student);

        student.trueStudent();
        if (scanner.next().equals("да")) {
            System.out.println("Хотите ознакомиться с вашей ведомостью?(да/нет)");
        } else return;
        if (scanner.next().equals("да")) {

            statement1.setGrade(10, "Контрольная работа ", "25.10.25");
            statement2.setGrade(12, "самос", "12.09.25");
            statement3.setGrade(134, "просто", "01.11.25");
            statement4.setGrade(11, "просто", "01.11.25");
            statement5.setGrade(124, "просто", "01.11.25");
            statement5.setGrade(14, "просто", "01.11.25");
            statement1.setGrade(4, "просто", "01.11.25");
        } else return;

        System.out.println("Хотите ознакомиться с общими баллами?(да/нет)");

        if(scanner.next().equals("да")) {
            statement1.showAll();
            statement2.showAll();
            statement3.showAll();
            statement4.showAll();
            statement5.showAll();
        } else return;

        System.out.println("Хотите ознакомиться со средним баллом по всем предметам?(да/нет)");
        if(scanner.next().equals("да")) {
            double s = statement1.summa[0] + statement2.summa[1] + statement3.summa[2]+ statement4.summa[3] + statement5.summa[4];
            System.out.println("Ваш общий средний балл - " + s/5);
        }


    }
}


