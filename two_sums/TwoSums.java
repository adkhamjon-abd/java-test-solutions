import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class TwoSums {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 5, 6, 7, 8));
        int targetSum = 13;

        List<Integer> result = twoSum(list, targetSum);
        if (!result.isEmpty()) {
            System.out.println("Result: " + result);
        } else {
            System.out.println("The return list is empty for: " + targetSum);
        }
    }


    public static List<Integer> twoSum(List<Integer> list, int targetSum){
        int difference;
        HashMap<Integer, Integer> map = new HashMap<>();
        int index = 0;
        for(Integer number : list){
            difference = targetSum - number;
            if (map.containsKey(difference)){
                return List.of(map.get(difference), index);
            }
            map.put(number,index);
            index++;
        }
        return new ArrayList<>();
    }
}
