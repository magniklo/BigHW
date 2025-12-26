package Animals;

import java.util.Random;

public class Grasshopper extends Animal {
    public Grasshopper(String name){
        super(name);
    }
    public void move(){
        Random random = new Random(); // получаем псевдо случайное число
        int direction = random.nextInt(3); // 0 - назад; 1 - направо; 2 - впереред
        switch(direction){
            case 0: if (y < Game.HEIGHT) y = y + 2; break;
            case 1: if (x < Game.WIDTH) x++; break;
            case 2: if (y < Game.HEIGHT) y++; break;
        }
    }

}
