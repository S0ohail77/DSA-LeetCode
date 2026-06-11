import java.util.Arrays;
import java.util.Collections;

public class BasicSorting {
    public static void bubbleSort(Integer arr[]){
        for (int turn= 0; turn<arr.length-1; turn++){// n times(time complexity)
            for(int j = 0; j<arr.length-1-turn; j++){//n-2 -turn(-||-)

                if (arr[j]< arr[j+1]){
                    //swap
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1] = temp;

                }
            }
        }
    }
public static void printArr(Integer arr[]){
    for(int i =0; i<arr.length; i++){
        System.out.print(arr[i] + " ");

    }
    System.out.println();

}
public static void selectionSort(Integer arr[]) {
    for(int i = 0; i<arr.length-1; i++){
        int minPos = i;
        for(int j = i+1; j<arr.length; j++){
            if(arr[minPos]> arr[j]){
                minPos=j;

            }
        }
        //swap
        int temp= arr[minPos];
        arr[minPos]= arr[i];
        arr[i] = temp;


    }
    
}
public static void insertionSort(Integer arr[]){
    for(int i = 1; i<arr.length; i++){
        int curr= arr[i];
        int prev = i-1;
        // finding out the correct pos to insert
        while (prev >=0 && arr[prev] > curr) {
            arr[prev+1] = arr[prev];
            prev--;
            
        }
        arr[prev+1]= curr;

    }
}
    
    
    public static void main(String []args){
       Integer arr[] = {5,4,1,3,2};
        //insertionsort(arr)
      Arrays.sort(arr, 0, 3, Collections.reverseOrder());
    printArr(arr);

     }
}
// for accending order [ Arrays.sort(arr, 0 ,3);]
// for disending order [Arrays.sort(arr, collection.reverseOrder);]

