public class Abstraction {
    public static void main(String args[]){
        Mustang myhorse = new Mustang();
        //animal --> horse --> mustang



        
    }
}
 abstract class animal{
    String color;
    animal(){
        System.out.println("animal constructor called");
    }
    void eat(){
        System.out.println("eats");

    }
    abstract void walk();
}
class Horse extends animal{
    Horse(){
        System.out.println("horse constructor called");
    }
    void Changecolor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walk on 4 legs");
    }

}
class Mustang extends Horse{
    Mustang(){
        System.out.println("Mustang constructor called");
    }
    
}
class chicken extends Horse{
    void Changecolor(){
        color = "white";
    }
    void walk(){
        System.out.println("walk on 2 legs");
    }
}
