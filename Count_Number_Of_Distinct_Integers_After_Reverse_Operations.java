import java.util.HashSet;
class Solution {
    public int countDistinctIntegers(int[] nums) {
       HashSet<Integer> set = new HashSet<>();
       for(int num : nums){
        set.add(num);
        int x = num;
        int rev = 0;
        while(x != 0){
            int pop = x % 10;
            x /= 10;
            rev = rev * 10 + pop;
        }
        set.add(rev);
       }
       return set.size();
    }
}
