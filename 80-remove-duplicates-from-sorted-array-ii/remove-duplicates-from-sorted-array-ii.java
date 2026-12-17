class Solution {
    public int removeDuplicates(int[] arr) {
        
        int n=arr.length;
        int i=0,j=0;
        while(j<n){
            int num=arr[j];
            int count=0;
            while(j<n && num==arr[j]){
                j++;
                count++;
            }
            count=Math.min(2,count);
            while(count-->0){
                arr[i++]=num;
            }
        }
        return i;
    }
}