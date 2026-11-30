import java.util.*;

class IsogramChecker {

    boolean isIsogram(String phrase) {
        String[] charArr = phrase.replaceAll("[\\s-]+","").toLowerCase().split("");
        Set<String> arr = new HashSet<String>(Arrays.asList(charArr));
        return charArr.length == arr.size();
    }

}
