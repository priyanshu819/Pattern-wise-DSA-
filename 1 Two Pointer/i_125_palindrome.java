import java.util.ArrayList;
import java.util.List;

class i_125_palindrome{
    public static void main(String[] Args){
        String s="A man, a plan, a canal: Panama";
        boolean ans=isPalindrome(s);
        System.out.println(ans);
    }
    static boolean isPalindrome(String s){
       int n=s.length();
       List<String> a=new ArrayList<>();

       
       // Cleaning The Array
       for(int i=0; i<n; i++){
          char c=s.charAt(i);
          if((c>64 && c<91) || (c>96 &&c<123) || (c>47 &&c<58)){
            if(c>64 && c<91){
                c=(char)(c+32);
            }
            a.add(String.valueOf(c));
          }
       }

       //create the original String
       String Original=String.join("",a);
       
       // Reverse The List
       n=a.size();
       int left=0, right=n-1;
       while(left<right){
          String temp=a.get(left);
          a.set(left,a.get(right));
          a.set(right,temp);
          left++;
          right--;
       }

       // Createing Reverse String
       String Reverse=String.join("",a);
       
       if(Original.equals(Reverse)){
          return true;
       }
       return false;
    }
}