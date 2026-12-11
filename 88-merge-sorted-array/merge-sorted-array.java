class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j = 0;
        int fullarray= m+n;
        int answer[] = new int[fullarray];
        int id = 0;
        while(i < m && j < n){
            if(nums1[i] <= nums2[j]){
                answer[id]= nums1[i];
                i++;
                id++;
            }
            else{
                answer[id]= nums2[j];
                id++;
                j++;
            }
        }
        while(j< n){
            answer[id]= nums2[j];
            id++;
            j++;
        }
         while(i < m){
            answer[id]= nums1[i];
            id++;
            i++;
        }
        for (int k = 0; k < m + n; k++) {
            nums1[k] = answer[k];
    }
}
}