import java.util.ArrayList;
public class PracticeOfAL {
    
    public static void main(String[] args) {
        ArrayList<Integer>Num = new ArrayList<>();
        Num.add(1);
        Num.add(2);
        Num.add(3);
        Num.add(4);
        System.out.println(Num);

        //Get
        int element =  Num.get(2);
        System.out.println(element);

        //remove
        Num.remove(2);
        System.out.println(Num);
        //set ele
        Num.set(1, 4);
        System.out.println(Num);
        //Contains ele
        System.out.println(Num.contains(3));
        System.out.println(Num.contains(12));
    }
}
