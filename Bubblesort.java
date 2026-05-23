public class Bubblesort {
    public static void printarray(int arr[]){
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {  // TC:- n^2
        int arr[] = {7,8,3,2,1};
        int n = 5;

        //bubble sort
        for(int i=0; i<n-1; i++)
        {
            for(int j=0; j<n-i-1; j++)
            {
                if(arr[j]> arr[j+1])
                {
                   // swap
                   int temp = arr[j];
                   arr[j] = arr[j+1];
                   arr[j+1] = temp;
                }
            }
        }
       System.out.print("Sorted Array is: ");
       printarray(arr);
    }
}
