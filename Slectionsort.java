public class Slectionsort {
    public static void printarray(int arr[]){
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {  // TC: 0(n^2)
        int arr[] = {7,8,3,2,1};
        int n = 5;
        
        //slection sort 
        for(int i =0; i<n-1; i++)
        {
            int smallest = i;
            for(int j=i+1; j<n; j++)
            {
                if(arr[smallest] > arr[j])
                {
                    smallest = j;
                }
            }
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        System.out.print("Sorted Array is: ");
        printarray(arr);
    }
}


