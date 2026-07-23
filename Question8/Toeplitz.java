public class Toeplitz{
  public static boolean dia(int arr[][]){
    int n=arr.length;// row
    int m=arr[0].length;// col
     for(int i=1;i<n;i++){
      for(int j=1;j<m;j++){
        if(arr[i][j]!=arr[i-1][j-1]){
          return false;
        }
      }
      
     }
     return true;
  }
  public static void main(String args[]){
    int arr[][]={{1,2,3,4},{5,5,2,3},{9,5,1,2}};
  boolean res=dia(arr);
    System.out.println(res);
    
  }
}