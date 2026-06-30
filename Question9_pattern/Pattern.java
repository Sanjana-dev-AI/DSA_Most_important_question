public class Pattern{
  public static void InvertedTri(int n){
    for(int i=0;i<n;i++){
      for(int j=0;j<n-i;j++){
        System.out.print("*");
      }
      System.out.println();
    }

  }
  public static void Triangle(int n){
      for(int i=0;i<n;i++){
       for(int j=0;j<=i;j++){
        System.out.print("*");
      }
      System.out.println();
    }
  }
  public static void Question1(int n){
    for(int i=0;i<n;i++){
      int count=1;
      for(int j=0;j<=i;j++){
        
        System.out.print(count+" ");
        count++;
      }
      System.out.println();
    }
  }
  public static void CharecterPrint(int n){
    for(int i=0;i<n;i++){
      int count=i;
      for(int j=0;j<=i;j++){
        System.out.print((char)(97+count)+" ");
        count++;
      }
      System.out.println();
    }
    
  }
    public static void CharecterPrint2(int n){
    for(int i=0;i<n;i++){
         
      int count=i+1;
      for(int j=0;j<=i;j++){
        System.out.print((char)(97+count)+" ");
        count++;
      }
      System.out.println();
    }
    }

    public static void CharecterPrint3(int n){
      char ch='A';
      for(int i=0;i<n;i++){
        for(int j=0;j<=i;j++){
          System.out.print(ch+" ");
          ch++;
        }
        System.out.println();
      }
    
  }
  public static void main(String args[]){
    int n=5;
    InvertedTri(n);
    System.out.println();
    Triangle(n);
    System.out.println();
    Question1(n);
    System.out.println();
    CharecterPrint(n);
    System.out.println();
    CharecterPrint2(n);
    System.out.println();
    CharecterPrint3(n);
  }
}