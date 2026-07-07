public class Reverse{

  public static void main(String args[]){
    String str=" i love my man";
    String ans[]=str.split(" ");
    for( int i=ans.length-1;i>=0;i--){
      System.out.print(ans[i]+" ");
    }
  }
}