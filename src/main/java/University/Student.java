package University;

public class Student {
    String name;
    String group;
    //int allRating;
    public Student(String name,String group) {
        this.name = name;
        this.group = group;
    }

    public void trueStudent() {
        System.out.println("Вы " + name + ", группа " + group + "?(да/нет)");
    }

    public String  writeStudent() {
        return "Студент: " + name;
    }
}
