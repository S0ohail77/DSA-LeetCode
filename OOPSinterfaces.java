public class OOPSinterfaces {
    public static void main(String args[]){
        Bear b  = new Bear();
        b.veg();
        b.nonveg();
    }
}

interface ChessPlayer{
    void moves();

}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("left, right, up, down, daigonal(all four sides)");
        
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("left, right, up, down");
        
    }
}

class king implements ChessPlayer{
    public void moves(){
        System.out.println("left, right, up, down, daigonal(by 1 setp)");
        
    }
}

// HW problem

interface harbivorces{
    void veg();
}

interface carnivorce{
    void nonveg();

}

class Bear implements harbivorces, carnivorce{
   public void veg(){
        System.out.println("eat grass");
    }
    public void nonveg(){
        System.out.println("eat meat");
    }
}