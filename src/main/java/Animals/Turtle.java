package Animals;

import java.util.Random;

public class Turtle extends Animal {
    public Turtle(String name){
        super(name);

    }
    public void move(){
        Random random = new Random();
        int direction = random.nextInt(3); // 0 - назад; 1 - направо; 2 - впереред
        switch(direction){
            case 0: if (y > 0) y--; break;
            case 1: if (x < Game.WIDTH) x++; break;
            case 2: if (y < Game.HEIGHT) y++; break;
        }
    }

}
