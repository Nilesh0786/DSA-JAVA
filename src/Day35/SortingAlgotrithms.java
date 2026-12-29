package Day35;

public class SortingAlgotrithms {
    static void bubbleSort(int arr[])
    {
         int n = arr.length;
          for(int i = 0; i<n-1;i++)
          {
              for(int  j =0; j<n-i-1;j++){
                  if(arr[j]>arr[j+1]){
                      // now we do the swapping of element
                      int temp = arr[j];
                      arr[j] = arr[j + 1];
                      arr[j + 1] = temp;
                  }
              }
          }

          for(int k:arr){
              System.out.print(" "+ k);
          }


    }

    static void selectionSort(int arr[])
    {
        int n = arr.length;
        for(int i = 0; i<n-1;i++)
        { int minIndex = i;
            for(int  j =i+1; j<n;j++){
                if(arr[j]>arr[minIndex]){
                    minIndex=j;
                    // now we do the swapping of element

                }

            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        for(int k:arr){
            System.out.print(" "+ k);

        }


    }

    static void main(String[] args) {
        int arr[]={4,5,8,1,3,7};
        bubbleSort(arr);
        System.out.println(" ");
        selectionSort(arr);
    }
}
