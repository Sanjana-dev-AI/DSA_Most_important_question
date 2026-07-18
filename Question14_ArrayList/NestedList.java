import java.util.*;
public class NestedList{
  public static void main(String args[]){
    ArrayList<ArrayList<Integer>> mainList=new ArrayList<>();
    ArrayList<Integer> list=new ArrayList<>();
    list.add(3);
    list.add(4);

    ArrayList<Integer> list1=new ArrayList<>();
    list1.add(5);
    list1.add(4);
    ArrayList<Integer> list2=new ArrayList<>();
    list2.add(3);
    list2.add(4);
    mainList.add(list);
    mainList.add(list1);
    mainList.add(list2);
    // for(int i=0;i<mainList.size();i++){
    //   ArrayList<Integer> currentList=mainList.get(i);
    //   for(int j=0;j<currentList.size();j++){
    //     System.out.print(currentList.get(j)+" ");
    //   }
    //   System.out.println();
    // }
    System.out.println(mainList);
  }
}