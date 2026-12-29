class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answers = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++){
            int low = i+1;
            int high = nums.length - 1;

            if(i > 0 && nums[i-1] == nums[i]) continue;

            while(low < high){
                int curTarget = -nums[i];
                if(nums[low] + nums[high] == curTarget){
                    List<Integer> answer = new ArrayList<>();
                    answer.add(nums[i]);
                    answer.add(nums[low]);
                    answer.add(nums[high]);
                    answers.add(answer);
                    low++;
                    high--;
                    while(low < nums.length - 1 && nums[low] == nums[low-1]) low++;
                    while(high > 0 && nums[high] == nums[high+1]) high--;

                }else if(nums[low] + nums[high] > curTarget){
                    high--;
                }else{
                    low++;
                }
            }
        }

        return answers;
    }
}
