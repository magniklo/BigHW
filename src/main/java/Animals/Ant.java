package Animals;

import java.util.Random;

public class Ant extends Animal{
    public Ant(String name){
        super(name);

    }
    public void move(){
        Random random = new Random();
        int direction = random.nextInt(4); // 0 - назад; 1 - направо; 2 - впереред, 3 - назад
        switch(direction){
            case 0: if (y > 0) y--; break;
            case 1: if (x < Game.WIDTH) x++; break;
            case 2: if (y < Game.HEIGHT) y++; break;
            case 3: if (x > 0) x--; break;
        }
    }

}
