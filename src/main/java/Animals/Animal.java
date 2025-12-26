package Animals;

public abstract class Animal {
    public String name;
    protected int x;
    protected int y;


    public Animal(String name){
        this.name = name;
        this.x = 0;
        this.y = 0;
    }

    public abstract void move();

    public void StartPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
}
