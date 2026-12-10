class Solution {
    public int[] twoSum(int[] numbers, int target) {
       //index 1 se chalu hai leetcode me lekin java me xero se hai so 
       //ek pointer start me aur ek end me 
       int i = 0;
       int j = numbers.length - 1;
       //then ek while loop because while loop tab tak chalega jab tak condition statisfy na ho jaye 
       // i j ko cross na kr jaye array me isliye i < j
       //[2,7,11,15]
       while(i <  j ){
        int sum = numbers[i]+numbers[j];
        if(target == sum ){
            return new int[]{i + 1 , j +1};
            //onr based oindexing ke liye + 1 karna hoga
            //i= 0 + 1 = 1 , J = 1+ 1 = 2;
            //i = 1 j = 2
        }
        else if(target < sum ){
            j--;
        }else{
            i++;
        }
       }
       return new int[]{i- 1 , j - 1 };
       //i = 0 ; j = 1
    }
}