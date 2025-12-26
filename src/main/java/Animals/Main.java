package Animals;

public class Main {
    public static void main(String[] args) {

        Ant ant = new Ant("Муравей");
        Something something = new Something("Нечто");
        Turtle turtle = new Turtle("Черепаха");
        Grasshopper grasshopper = new Grasshopper("Кузнечик");
        ant.StartPosition(0, 0);
        something.StartPosition(0, 1);
        turtle.StartPosition(1, 0);
        grasshopper.StartPosition(1, 1);

        int step = 1;
        boolean gamer = true;

        while (gamer) {
            System.out.println("Шаг " + step++);

            ant.move();
            System.out.println("Муравей: (" + ant.getX() + ", " + ant.getY() + ")");
            if (ant.getX() >= 300 && ant.getX() <= 700 && ant.getY() >= 300 && ant.getY() <= 700) {
                System.out.println("Муравей победил!");
                break;
            }
            if (step % 14 == 0){
                something.move();
                System.out.println("Нечто: (" + something.getX() + ", " + something.getY() + ")");
                if (something.getX() >= 300 && something.getX() <= 700 && something.getY() >= 300 && something.getY() <= 700) {
                    System.out.println("Нечто победило!");
                    break;
                }
            }

            turtle.move();
            System.out.println("Черепаха: (" + turtle.getX() + ", " + turtle.getY() + ")");
            if (turtle.getX() >= 300 && turtle.getX() <= 700 && turtle.getY() >= 300 && turtle.getY() <= 700) {
                System.out.println("Черепаха победила!");
                break;
            }

            grasshopper.move();
            System.out.println("Кузнечик: (" + grasshopper.getX() + ", " + grasshopper.getY() + ")");
            if (grasshopper.getX() >= 300 && grasshopper.getX() <= 700 && grasshopper.getY() >= 300 && grasshopper.getY() <= 700) {
                System.out.println("Кузнечик победил!");
                break;
            }

            if (step > 1000) {
                System.out.println("Победителя нет.");
                gamer = false;
            }
        }
    }
}
