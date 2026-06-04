public class Md1{
  public static void main(String[] args){
    int arr[]={4,2,0,3,2,5};
    int n=arr.length;
    int k=5;
    int ans=0;
    for(int i=0;i<n;i++){
      for(int j=i+1;j<n;j++){
        int min=Math.min(arr[i],arr[j]);
         ans=ans+(min-arr[i]);
      }
      System.out.println(ans);
      
      
    }
    
  }
}