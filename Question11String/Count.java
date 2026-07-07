public class Count{
  public static void main(String args[]){
    String str="sanjana";
    int n=str.length();
    System.out.print(n);
    System.out.println();
    int count=0;
    for(int i=0;i< str.length();i++){
      count++;
    }
    System.out.print(count);
  }
}