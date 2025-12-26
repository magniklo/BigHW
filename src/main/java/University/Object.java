package University;

public class Object {
    String nameObject;
    Teacher teacher;
    public Object(String nameObject, Teacher teacher) {
        this.teacher = teacher;
        this.nameObject = nameObject;
    }

    public String  writeObject() {
        return "Предмет: " + nameObject + ", преподователь: " + teacher.writeTeacher();
    }
}
