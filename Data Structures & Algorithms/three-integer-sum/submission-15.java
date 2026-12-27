class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> answers = new ArrayList<>();

        for(int i = 0; i < nums.length; i++){
            if(i > 0){
                if(nums[i] == nums[i-1]) continue;
            }
            int j = i+1;
            int p = nums.length-1;
            int curTarget = -(nums[i]);

            while(j<p){
                
                if((nums[j]+nums[p]) == curTarget){
                    List<Integer> answer = new ArrayList<>();
                    answer.add(nums[i]);
                    answer.add(nums[j]);
                    answer.add(nums[p]);
                    answers.add(answer);
                    j++;
                    p--;
                    while(j < nums.length - 1 && nums[j] == nums[j-1]) j++;
                    while(p > 0 && nums[p] == nums[p+1]) p--;
                }else if((nums[j]+nums[p]) < curTarget){
                    j++;
                }else{
                    p--;
                    
                }
            }
        }

        return answers;
        
    }
}
