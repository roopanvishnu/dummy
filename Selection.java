
public class Selection{

    static void selectionSort(int[]arr){
        for (int i = 0;i< arr.length-1;i++){
            int minIndex = findMinIndex(arr,i);
            swap(arr, i, minIndex);
        }
    }
    //[6,4]

    static int findMinIndex(int[]arr , int start){
        int minIndex = start;
        for (int j = start;j<arr.length;j++){
            if(arr[j]<arr[minIndex]){
                minIndex = j;
            }
        }
        return minIndex;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {6,4};

        selectionSort(arr);

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}