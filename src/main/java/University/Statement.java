package University;

public class Statement {
    int CAPASITY = 5;


    Object object;
    Student student;
    int grade;
    String date;
    String AboutWhatObject;
    int [] summa = {0, 0, 0, 0, 0};

    public Statement(Object object, Student student) {
        this.object = object;
        this.student = student;
    }


    public void setGrade(int _grade, String AboutWhatObject, String date) {
        this.grade = _grade;
        this.AboutWhatObject = AboutWhatObject;
        this.date = date;

        System.out.println("Дата: " + date + "! " + object.writeObject() +  ", балл: " + grade + ", за что: " + AboutWhatObject);

        if (object.writeObject().contains("Алгебра и геометрия")) summa[0] += grade;
        if (object.writeObject().contains("Математический Анализ"))  summa[1] += grade;
        if (object.writeObject().contains("Дискретная математика"))  summa[2] += grade;
        if (object.writeObject().contains("Информатика и программирование"))  summa[3] += grade;
        if (object.writeObject().contains("Основы российской государственности"))  summa[4] += grade;

    }

    public void showAll() {
        if (object.writeObject().contains("Алгебра и геометрия")) System.out.println("Алгебра и геометрия - " + summa[0]);
        if (object.writeObject().contains("Математический Анализ")) System.out.println("Алгебра и геометрия - " + summa[1]);
        if (object.writeObject().contains("Дискретная математика")) System.out.println("Алгебра и геометрия - " + summa[2]);
        if (object.writeObject().contains("Информатика и программирование")) System.out.println("Алгебра и геометрия - " + summa[3]);
        if (object.writeObject().contains("Основы российской государственности")) System.out.println("Алгебра и геометрия - " + summa[4]);
    }



}