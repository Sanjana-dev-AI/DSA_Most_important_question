public class MergeSort{
  public static void PrintArr(int arr[]){
    for(int i=0;i<arr.length;i++){
      System.out.println(arr[i]);
    }
  }
  public static void MergeSort(int arr[],int st,int end){
    if(st>=end){
      return;
    }

    int mid=st+(end-st)/2;
    MergeSort(arr,st,mid);
    MergeSort(arr,mid+1,end);
    merge(arr,st,mid,end);
  }
  public static void merge(int arr[], int st, int mid, int end) {

    int temp[] = new int[end - st + 1];

    int i = st;
    int j = mid + 1;
    int k = 0;

    while (i <= mid && j <= end) {
        if (arr[i] < arr[j]) {
            temp[k] = arr[i];
            k++;
            i++;
        } else {
            temp[k] = arr[j];
            k++;
            j++;
        }
    }

    // Move these OUTSIDE the above loop
    while (i <= mid) {
        temp[k] = arr[i];
        k++;
        i++;
    }

    while (j <= end) {
        temp[k] = arr[j];
        k++;
        j++;
    }

    for (i = 0,k=0; i < temp.length; k++,i++) {
        arr[st+k] = temp[i];
    }
}
  public static void main(String args[]){
    int arr[]={2,4,3,8,6};
    MergeSort(arr, 0, arr.length - 1);
    PrintArr(arr);
  }
}