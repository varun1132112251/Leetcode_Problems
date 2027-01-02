class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int max = arr1[0];
        for(int i = 1; i < arr1.length; i++){
            if(max < arr1[i]){
                max = arr1[i];
            }
        }
        int[] count = new int[max+1];
        for(int i = 0; i < arr1.length; i++){
            count[arr1[i]] += 1;
        }a
        int[] res = new int[arr1.length];
        int index = 0;
        for(int i = 0; i < arr2.length; i++){
            while(count[arr2[i]] > 0){
                res[index++] = arr2[i];
                count[arr2[i]]--;
            }
        }
        for(int i = 0; i < count.length; i++){
            while(count[i] > 0){
                res[index++] = i;
                count[i]--;
            }
        }
        return res;
    }
}
