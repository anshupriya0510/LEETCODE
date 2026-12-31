class Solution {
    public int hammingWeight(int n) {
        if(n==0){
            return 0;
        }
        int count =0;
        while(n>0){
            int rem = n%2;
            
            if(rem==1){
                count++;
            } 
            n = n/2;
        }
        return count;
        
    }
}