public class Pascal{
  public static void main(String[] args){
    int n = 5;
    int[][] ans = new int[n][n];
    for(int i = 0; i < n; i++){
      for(int j = 0; j <= i; j++){
        if(i==j || j==0){
          ans[i][j] = 1;
        }
         else{
               ans[i][j] = ans[i-1][j-1] + ans[i-1][j];
      }
      System.out.print(ans[i][j] + " ");
      }
      System.out.println();
      System.out.println();
    }
  }
}