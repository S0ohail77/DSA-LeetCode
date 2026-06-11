public class Polymorphism {
    public static void main(String args[]){
        deer d = new deer();
        d.eat();
    }
}
//method overriding
class animal{
    void eat(){
        System.out.println("eats anithing");
    }
}
class deer extends animal{
    void eat(){
        System.out.println("eats grass");
    }
}




//method overloading
class calculator{
    int sum(int a, int b){
        return a+b;

    }
    float sum(float a, float b){
        return a+b;

    }
    int sum(int a, int b, int c){
        return a+b+c;
    }
}
