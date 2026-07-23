public class ToLowerCase{
  public static void toLower(String str){
    for(int i=0;i<str.length();i++){
      char ch=str.charAt(i);
      if(ch>='a' && ch<='z'){
        System.out.print(ch);
      }
      else{
         ch=(char)(ch+32);
        System.out.print(ch);

      }


    }
  }
  public static void main(String args[]){
    String  str="hellO";
    toLower(str);
  }
}