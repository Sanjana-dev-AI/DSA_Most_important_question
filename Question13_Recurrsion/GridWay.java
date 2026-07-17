public  class GridWay{
  public static int countway(int i, int j,int n,int m){
    // base case
    if(i==n-1 || j== m-1){
      return 1;
    }
    else if(i==n ||j==m){
      return 0;
    }
  
    int count1=  countway(i+1,j,n,m);
     int count2= countway(i,j+1,n,m);  
      return count1+count2;

  }
  public static void main(String args[]){
    int i=0;
    int j=0;
    int n=2;
    int m=2;
   int res= countway(i,j,n,m);
   System.out.print(res);
 
  }

}