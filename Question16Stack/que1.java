import java.util.*;
public class que1{
public static void pop(Stack<Integer>st){
    st.pop();
    System.out.println(st);
  }






  public static void main(String args[]){
    //creating stack
    Stack<Integer>st=new Stack<>();
    st.add(10);
    st.add(30);
    st.add(40);
    st.add(50);
    System.out.println(st);
    pop(st);
  }
}