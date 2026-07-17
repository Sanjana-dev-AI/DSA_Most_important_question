import java.util.*;




public class RarrayList{
  public static void RarrList(ArrayList<Integer> list){
  int end=list.size()-1;
  for(int i=0;i<list.size()/2;i++){
    int temp=list.get(i);
    list.set(i, list.get(end));
    list.set(end, temp);
    end--;
  }
  }
  public static void main(String[] args) {
    ArrayList<Integer> list=new ArrayList<>();
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    for(int i=list.size()-1;i>=0;i--){
      System.out.print(list.get(i)+" ");
    }
    System.out.println();
    RarrList(list);
    for(int i=0;i<list.size();i++){
      System.out.print(list.get(i)+" ");
    }
  }
}
