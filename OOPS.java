public class OOPS {
    public static void main(String[] args) {
        Pen s1 = new Pen();
        s1.setcolor("black");
       System.out.println(s1.getColor());
       s1.settip(5);
       System.out.println(s1.getTip());
        
      

       
    }  
}






 class Pen{
   private String color;
   private int tip;

        String getColor(){
            return this.color;// this = this keyword is used to refer to the current object
        }
        int getTip(){
        return this.tip;
    }
    void setcolor(String newColor){
        this.color = newColor;
    }
    
    void settip(int newTip){
        this.tip = newTip;

    }
}


  
  

