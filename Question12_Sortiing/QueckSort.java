public  class QueckSort{
  public static void PrintArr(int arr[]){
    for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]+" ");
    }
  }
  public static  void Qucksort(int arr[], int st,int end){
    if(st >= end){
    return;
}
    int PivotIndex=Partitian(arr,st,end);
    Qucksort(arr,st,PivotIndex-1);//left
    Qucksort(arr,PivotIndex+1,end);//right
  }
  public static int Partitian(int arr[],int st,int end){
    int i=st-1;
    int pivot=arr[end];
    for(int j=st;j<end;j++){
      if(arr[j]<=pivot){
        i++;
        int temp= arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
      }
    }
        i++;
        int temp= pivot;
        arr[end]=arr[i];
        arr[i]=temp;      
        return i;
  }
  public static void main(String args[]){
    int arr[]={1,3,8,4};
   
    Qucksort(arr,0,arr.length-1);
     PrintArr(arr);

  }

}