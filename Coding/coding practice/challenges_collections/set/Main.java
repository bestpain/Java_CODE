package challenges_collections.set;

import org.w3c.dom.css.Counter;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        uniqueWordCounter();
    }

    public static void uniqueWordCounter() {
        Scanner scanner = new Scanner(System.in);
        StringBuilder stringBuilder = new StringBuilder();
        Set<String> uniqueWords = new LinkedHashSet<>();
        System.out.println("Enter the Paragraph:\n");

        while (true) {
            String line = scanner.nextLine();
            if(line.isEmpty()) break;
            stringBuilder.append(" ").append(line);
        }

        String input = new String(stringBuilder).trim();
        String[] words = input.split(" ");
        Arrays.sort(words);
        for(String word: words){
            uniqueWords.add(word);
        }
        System.out.println(uniqueWords.size());
        System.out.println(uniqueWords);
    }
}
