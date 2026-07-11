public class Que1{
  public static void main(String args[]){
    int arr[]={1,2,3,4,5};
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
    }
    int max=arr[0];
    for(int i=1;i<arr.length;i++){
      if(arr[i]>max){
        max=arr[i];
      }
    }
    System.out.println("Max value is "+max);

  }
}