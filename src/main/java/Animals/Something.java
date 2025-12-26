package Animals;

import java.util.Random;

public class Something extends Animal{
    public Something(String name){
        super(name);
    }
    public void move(){
        Random random = new Random(); // получаем псевдо случайное число
        this.x = random.nextInt(1000);
        this.y = random.nextInt(1000);
    }

}