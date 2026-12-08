public class Min_Avg_Diff {
     public int right(int r, int nums[]) {
        long sum = 0;
        int count = 0;
        for (int x = r; x >= 0; x--) {
            sum += nums[x];
            count++;
        }
        return (int)(sum / count);
    }
    public int left(int l, int nums[]) {
        long sum = 0;
        int count = 0;
        for (int x = l; x < nums.length; x++) {
            sum += nums[x];
            count++;
        }
        if (count == 0) {
            return 0;
        }
        return (int)(sum / count);
    }
    public int minimumAverageDifference(int[] nums) {
        long min = Integer.MAX_VALUE;
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightAvg = right(i, nums);
            int leftAvg = left(i + 1, nums);
            int diff = Math.abs(rightAvg - leftAvg);
            if (diff < min) {
                min = diff;
                result = i;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Min_Avg_Diff mad=new Min_Avg_Diff();
        int nums[]={2,5,3,9,5,3};
        System.out.println(mad.minimumAverageDifference(nums));
    }
}
