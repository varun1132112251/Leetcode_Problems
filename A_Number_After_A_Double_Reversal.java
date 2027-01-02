class Solution {
    public boolean isSameAfterReversals(int num) {
        int x = num;
        int rev1 = 0;
        while(x != 0){
            int pop = x % 10;
            x /= 10;
            rev1 = rev1 * 10 + pop;
        }
        x = rev1;
        int rev2 = 0;
        while(x != 0){
            int pop = x % 10;
            x /= 10;
            rev2 = rev2 * 10 + pop;
        }
        return rev2 == num;
    }
}
