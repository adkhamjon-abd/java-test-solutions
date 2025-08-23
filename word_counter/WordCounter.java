import java.util.*;

public class WordCounter {
    private static HashMap<String, Integer> countedWords;

    private static ArrayList<String> wordsByFrequency;

    private static int frequency;
    public static void main(String[] args) {

        System.out.println("Hello, IntelliJ!");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the text line: ");
        String line = scanner.nextLine();

        countedWords = countWords(line);

        try {
            System.out.println("Enter the frequency: ");
            frequency =  scanner.nextInt();
        }catch (Exception e){
            System.out.println("Invalid input (integer required)");
        }

        Integer frequencyInt = Integer.valueOf(frequency);

        ArrayList<String> wordsByFrequency = getWordsByFrequency(frequencyInt, countedWords);

        for (String word : wordsByFrequency){
            System.out.println(word);
        }

    }

    public static HashMap<String, Integer> countWords(String line){
        HashMap<String, Integer> countWords = new HashMap<>();

        for (String word : line.split(" ")){
            countWords.put(word, countWords.getOrDefault(word, 0) + 1);
        }

        return countWords;
    }

    public static ArrayList<String> getWordsByFrequency(Integer frequency, HashMap<String, Integer> countedWords){
        ArrayList<String> wordsByFrequency = new ArrayList<>();

        for(Map.Entry<String, Integer> entry : countedWords.entrySet()){
            String key = entry.getKey();
            Integer value = entry.getValue();

            if(Objects.equals(value, frequency)){
                wordsByFrequency.add(key);
            }
        }
        return wordsByFrequency;
    }
}
