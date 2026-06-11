public class diagonal {
    public static void diagonalSum(int matrix[][]){
        int sum= 0;
        for(int i = 0; i<matrix.length; i++){
            for(int j = 0; j<matrix[0].length; j++){               //[this is for high complexity]
                if(i == j){
                   sum+= matrix[i][j];

                }
                else if (i+j == matrix.length-1){
                    sum+= matrix[i][j];

             
                     }
                    
            }
        }
      }
      
        // for (int i = 0; i<matrix.length; i++){          //[this is for linear complexity]
        //pd;
        //sum+= matrix[i][i];
        //sd;
        //if(i!= matrix.length-1-i)
        //sum+= matrix[i][matrix.length-1-i];

    //}
      //  return sum;
    //}
      
   
    public static void main(String [] args){
        int matrix[][] = {{1 , 2, 3, 4 },
                            {5, 6, 7, 8},
                        {9, 10, 11, 12},
                    {13, 14, 15, 16}};
    }
  }
  

