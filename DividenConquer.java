public class DividenConquer {
    public static void printArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    public static void mergeSort(int arr[], int si, int ei){
        //base
        if(si >= ei){
            return;
        }
        //kaam
        int mid = si+(ei-si)/2;
        mergeSort(arr, si, mid);//left part
        mergeSort(arr, mid+1, ei);//right part
        merge(arr, si, mid, ei);

    }
    public static void merge(int arr[], int si, int mid, int ei){
        int temp []= new int[ei-si+1];
        int i = si;//left
        int j = mid+1;//right
        int k = 0;

        while(i <= mid && j <= ei ){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;

            }else{
                temp[k] = arr[j];
               j++;
                
            }
            k++;

        }
        while(i<=mid){
            temp[k++]= arr[i++];

        }
        while(j<=ei){
            temp[k++] = arr[j++];
        }
        // copy temp into org
        for(k = 0, i = si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }

        // TC = O(logn)
        // SC = O(n)

    }


    public static void quickSort(int arr[], int si, int ei){
       //base
       if(si >= ei){
        return;
       }
        //kaam
        //partition
        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx-1);// left
        quickSort(arr, pIdx+1, ei);// right


      
    }
    public static int partition(int arr[] , int si, int ei){
        int poivt = arr[ei];
        int i = si-1;

        for(int j = si; j<ei; j++){
            if(arr[j]<= poivt){
                 i++;
                 //swap
                int temp = arr[j];
                arr[j] = arr [i];
                arr[i] = temp;
               
            }

        }
         i++;
        int temp = arr[ei];
                arr[ei] = arr [i];
                arr[i] = temp;
               
                return i;

    }

    
    public static void main(String args[]){
        int arr[] = {6, 3, 9, 8, 2, 5, -5};
        quickSort(arr, 0, arr.length-1);
        printArr(arr);
    }

}