public  class SubArray{
  public static void subArray(int arr[]){
     for(int i=0;i<arr.length;i++){
      for(int j=i;j<arr.length;j++){
        for(int k=i;k<=j;k++){
          System.out.print(arr[k]+" ");
        }
        System.out.println();
      }
    }
  }
  public static void sumOfSubArray(int arr[]){
    int sum=0;
    for(int i=0;i<arr.length;i++){
      for(int j=i;j<arr.length;j++){
        for(int k=i;k<=j;k++){
          sum+=arr[5];
        }
      }
    }
    System.out.println("sum of subarray is: "+sum);
  }
  public static void maxSumOfSubArray(int arr[]){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      for(int j=i;j<arr.length;j++){
        int sum=0;
        for(int k=i;k<=j;k++){
          sum+=arr[k];
        }
        if(sum>max){
          max=sum;
        }
      }
    }
    System.out.println("max sum of subarray is: "+max);
  }
  public static void main(String args[]){
    int arr[]={1,2,3,4,5};
    subArray(arr);
    System.out.println();
    sumOfSubArray(arr);
    System.out.println();
    maxSumOfSubArray(arr);
  }
}