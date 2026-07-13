import java.util.ArrayList;

public class Permutations {
    public static void main(String[] args){
        permute("","abc");
        checkInclusion("ab", "eabdio");
    }
    //normal perumutation of strings
    public static void permute(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        for(int i=0;i<p.length()+1;i++){
            String f=p.substring(0,i);
            String s=p.substring(i,p.length());
            permute(f+ch+s,up.substring(1));
        }
    }


    //leetcode :567 - TLE issue try sliding window+frequency
    public static void checkInclusion(String s1, String s2) {
        ArrayList<String> str=permute1("",s1);
        for(String s:str){
            if(s2.contains(s)){
                System.out.println("true");
            }
        }
        System.out.println("false");
        
    }
    public static ArrayList<String> permute1(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list= new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans= new ArrayList<>();
        char ch=up.charAt(0);
        for(int i=0;i<=p.length();i++){
            String f=p.substring(0,i);
            String s=p.substring(i,p.length());
            ans.addAll(permute1(f+ch+s,up.substring(1)));
        }
        return ans;
    }

}
