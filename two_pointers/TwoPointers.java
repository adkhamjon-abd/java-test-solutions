public class TwoPointers {
    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3, 3};

        int first = 0;
        for (int second = 1; second <= nums.length - 1; second++){
            if (nums[first] != nums[second]){
                first += 1;
                nums[first] = nums[second];
            } else if (nums[first] == nums[second]) {
                continue;
            }
        }

        int newLength = first + 1;

        System.out.print("[");
        for (int i = 0; i < newLength; i++) {
            System.out.print(nums[i]);
            if (i < newLength - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
