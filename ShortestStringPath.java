public class ShortestStringPath {
    public static float GetShortestPath(String path){
        int X  = 0 , Y = 0;
        for(int i = 0; i< path.length(); i++){
            char dir = path.charAt(i);
            
            //South
            if(dir== 'S'){
                Y--;

            }
            else if (dir=='N'){
                Y++;

            }
            else if(dir== 'W'){
                X--;

            }
            else{
                X++;

            }
        }
        int X2 = (X*X);
        int Y2 = (Y*Y);

        return (float) Math.sqrt(X2 + Y2);
    }
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(GetShortestPath(path));
        
    }
    
}

//that is a single loop with linear complexity