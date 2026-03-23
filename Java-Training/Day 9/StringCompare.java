import java.util.*;

public class StringCompare {

    public static void main(String[] args) {

        List<String> words = new ArrayList<>();

        words.add("Hello");
        words.add("Me");
        words.add("Programming");
        words.add("Java");

        // Sort strings based on length
        Comparator<String> lengthComparator = (a, b) -> {
            return Integer.compare(a.length(), b.length());
        };

        Collections.sort(words, lengthComparator);

        System.out.println("Sorted based on length:");
        for (String w : words) {
            System.out.println(w);
        }
    }
}