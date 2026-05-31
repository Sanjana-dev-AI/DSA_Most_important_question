import java.util.*;
public class Que1{
  public static void main(String args[]){
    int num[]={1,2,13,3,4,5,5,6,6,6};
    int n=num.length;
    HashSet<Integer> hs=new HashSet<>();
    for(int i=0;i<num.length;i++){
      hs.add(num[i]);
      System.out.println(hs);
    }
    System.out.println();
    System.out.println(hs);
    System.out.println(hs.size());

  }
}