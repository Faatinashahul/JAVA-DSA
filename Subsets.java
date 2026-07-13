import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Subsets {
    public static void main(String[] args) {
        String s="abb";
        System.out.println(skip(s,""));

        skip1(s,"");

        List<List<Character>> string=subset(s);
        for(List<Character> ch: string){
            System.out.println(ch);
        }
        
        int[] arr={1,2,2};
        List<List<Integer>> num=subsetDuplicate(arr);
        for(List<Integer> ch: num){
            System.out.println(ch);
        }   
    }

    //prints all subset of a string(recursion - returning as arraylist)
    public static ArrayList<String> skip(String s,String p){
        if(s.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        char c=s.charAt(0);
        ArrayList<String> left=skip(s.substring(1),p+c);
        ArrayList<String> middle=skip(s.substring(1),p+(c+0));//ascii value
        ArrayList<String> right=skip(s.substring(1),p);
        left.addAll(right);
        left.addAll(middle);
        return left;
    }

   //prints all subset of a string(recursion - easy )
    public static void skip1(String s,String p){
        if(s.isEmpty()){
            System.out.println(p);
            return;
        }
        char c=s.charAt(0);
        skip1(s.substring(1),p+c);
        skip1(s.substring(1),p);
    }


    //prints all subset of a string(iteration)
    public static List<List<Character>> subset(String s){
        List<List<Character>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());

        for(char c:s.toCharArray()){
            int n=outer.size();
            for(int i=0;i<n;i++){
                List<Character> internal=new ArrayList<>(outer.get(i));
                internal.add(c);
                outer.add(internal);
            }
        }
        return outer;
    }

    //how to prevent duplicates
    public static List<List<Integer>> subsetDuplicate(int[]arr){
        Arrays.sort(arr);
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        int s=0;
        int e=0;
        for(int num=0;num<arr.length;num++){
            s=0;
            if( num > 0 && (arr[num]== arr[num-1])){
                s=e+1;
            }
            e=outer.size()-1;

            int n=outer.size();
            for(int i=s;i<n;i++){
                List<Integer> internal=new ArrayList<>(outer.get(i));
                internal.add(arr[num]);
                outer.add(internal);
            }
        }
        return outer;
    }

}