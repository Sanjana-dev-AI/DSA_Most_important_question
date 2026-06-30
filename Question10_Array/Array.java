import java.util.*;
public class Array{
  public static void Input(int arr[],scanner sc){
    for(int i=0;i<arr.length;i++){
      arr[i]=sc.nextInt();
    }
  }
  public static void Print(int arr[]){
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
    }
    

  }
  public static void main(String args[]){
    int arr[]=new int[3];
    String str[]=new String[3];
    System.out.println("enter the no of your marks");
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the your phy marks: ");
    arr[0]=sc.nextInt();
    System.out.println("enter the your math marks: ");
    arr[1]=sc.nextInt();
    System.out.println("enter the your chem marks");
    arr[2]=sc.nextInt();
    System.out.println(" % of your marks is");
    double res=((arr[0]+arr[1]+arr[2])/300.0)*100;
    System.out.println("your % is: "+ res);
    System.out.println();
    Input(arr,sc);
    Print(arr);
   



  }
}