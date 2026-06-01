import java.util.*;
public class TwoDarray{
  public static void main(String[]args){
    int arr[][]={
      {1,2,3,4},
      {5,6,7,8},
      {9,10,11,12},
      {13,14,15,16}
    };
    boolean found = false;
    for(int i=0;i<4;i++){
      for(int j=0;j<4;j++){
    //     if(arr[i][j]==10){
    //       found = true;
    //       break;
    //     }
    //   }
    // }
    // if(found){
    //   System.out.println("Element is present");
    // }
    // else{
    //   System.out.println("Element is not present");
    System.out.print(arr[i][j] +" ");
    }
    System.out.println();
    }
  }
}