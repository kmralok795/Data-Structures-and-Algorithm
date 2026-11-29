import java.util.*;
class Main{
    public static int findMirrorException(int[] nums){
        HashSet<Integer> set=new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        
        for(int num: set){
            int original=num;
            int reverse=0;
            while(num!=0){
                int digit=num%10;
                reverse=reverse*10+digit;
                num=num/10;
            }
            
            if(!set.contains(reverse)){
                return original;
            }
        }return -1;
    }
    public static void main(String ar[]){
        System.out.println("Mirror Exception: "+findMirrorException(new int[]{19, 18, 18, 91}));
        System.out.println("Mirror Exception: "+findMirrorException(new int[]{7}));
    }
}
