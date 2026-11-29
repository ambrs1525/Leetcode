class Solution {
    public int reverse(int a){
        int temp = a;
        int digit =0;
        int sum =0;
        while(temp!=0){
            digit = temp%10;
            temp = temp/10;
            sum = sum*10+digit;
        }
        return sum;
    }
    public int findMirrorException(int[] nums) {
       HashSet<Integer>set = new HashSet<>();
        for(int i =0;i<nums.length;i++){
              set.add(nums[i]);
        }
        for(int i =0;i<nums.length;i++){
            int result = reverse(nums[i]);
            if(!set.contains(result)){
                return nums[i];
                
            }
        }
        return -1;
    }
}