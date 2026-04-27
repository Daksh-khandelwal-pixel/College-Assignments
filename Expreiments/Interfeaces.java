package Expreiments;

interface Drawable {
    void draw();
}

interface Resizable{
    void resize(int f);
}

class Square implements Drawable,Resizable{
    int side;
    Square(int side){
        this.side = side;
    }

    public void draw(){
        System.out.println("Square with size = "+ side);
    }
    public void resize(int f){
        side *=f; // scale the side
    }
}

public class Interfeaces {
    public static void main(String[] args) {
        Square sq = new Square(5);
        sq.draw();
        sq.resize(60);
        sq.draw();
    }
}
