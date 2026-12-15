class Solution {

    HashMap<Integer,Integer> map = new HashMap<>();

    int find(int x){
        if(map.get(x)!=x){
            map.put(x,find(map.get(x)));
        }
        return map.get(x);
    }
    
    public int minOperations(int[] nums) {

        for(int x: nums){
            map.put(x,x);
        }
        int ans=0;

        for(int i=0;i<nums.length;i++){
            int a= find(nums[i]);
            int b = find(nums[nums.length-1-i]);

            if(a!= b){
                map.put(a,b);
                ans++;
            }
        }
        return ans;
    }
}