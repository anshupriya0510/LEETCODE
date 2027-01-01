class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> ans = new HashSet<>();
        Set<Integer> curr = new HashSet<>();
        for(int num: arr ){
            Set<Integer> next = new HashSet<>();
            next.add(num);
            for(int x:curr){
                next.add(x|num);

            }
            curr = next;
            ans.addAll(curr);
        }
        return ans.size();
        
    }
}