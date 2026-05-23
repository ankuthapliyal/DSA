public class Insertionsort {
     public static void printarray(int arr[]){
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {7,8,3,2,1};
        int n = 5;

        //insertion sort
        for(int i=1; i<n; i++)
        {
            int current = arr[i];
            int j = i-1;
            while(j>= 0 && current < arr[j])
            {
                arr[j+1] = arr[j];
                j--;
            }
            //Placement 
            arr[j+1] = current;
        }
         System.out.print("Sorted Array is: ");
         printarray(arr);
    }
}
