 public class TillingProb{
  public  static int tiling(int n){
    if(n==0 || n==1){
      return 1;
    }
    return tiling(n-1)+tiling(n-2);
  }


// remove duplicate charater
  public static void RemoveD(String str,int idx,boolean arr[],StringBuilder sb){
    // base condition
    if(idx==str.length()){
      System.out.println(sb);
      return;
    }

    char ch=str.charAt(idx);
    if((arr[ch-'a'])==true){
      RemoveD( str,idx+1,arr, sb);
    }
    else{
      arr[ch-'a']=true;
      RemoveD( str,idx+1,arr, sb.append(ch));
    }
  }



 // friend  pairing problem
  public static int friendPairing(int n){
    if(n==1 ||n==2){
      return n;
    }
    int ans1=friendPairing(n-1);
    int ans2=friendPairing(n-1)*friendPairing(n-2);
    int ans=ans1+ans2;
    return ans;
  }
  



  public static void PrintBinary(int n,int lastPlace,String str){
    if(n==0){
      System.out.println(str);
      return;
    }
   
    if(lastPlace==0){
      PrintBinary(n-1,1,str+"1");
      PrintBinary(n-1,0,str+"0");
    }
    else{
      PrintBinary(n-1,0,str+"0");
    }
  }




  public static void main(String args[]){
    int n=4;
    System.out.println(tiling(n));
    RemoveD("abccba",0,new boolean[26], new StringBuilder(""));
    System.out.println(friendPairing(3));
    PrintBinary(3,0,"");
  }
 }