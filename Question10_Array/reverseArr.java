public class reverseArr{
  public static void main(String args[]){
    int arr[]={1,2,3,4,5,23,8};
    int end=arr.length-1;
    for(int i=0;i<arr.length;i++){
      if(i<end){
        int temp=arr[i];
        arr[i]=arr[end];
        arr[end]=temp;
        end--;
      }
      System.out.print(arr[i]+" ");
    }
  }
}