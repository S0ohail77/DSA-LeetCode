public class Inheritance {
    public static void main(String args[]){
        
        bird chichi = new bird();
        chichi.fly();
        chichi.eat();
        chichi.color = "blue";
        System.out.println(chichi.color);
        chichi.teeth();
        chichi.breed();
        chichi.dance();
        

    }
}
class animal{
    
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breath(){
        System.out.println("breaths"
        );
    }
}
class mammals extends animal{
    void walk(){
        System.out.println("walk");
    }

}
interface dog{
    void breed();
}
class fish extends mammals{
    void swim(){
        System.out.println("swim");

    }
    interface shark{
        int teeth();
    }
}
class bird extends fish {
    void fly(){
        System.out.println("fly");
    }
    interface peacock{
        void dance();
    }
    public void breed(){
        System.out.println("golden retriver");
    }
    public int teeth(){
        System.out.println(55);
        return 55;
    }
    public void dance(){
        System.out.println("dance");
    }
}

// class fish extends animal{
//     int fins;

//     void swim(){
//         System.out.println("swim in the water");
//     }



