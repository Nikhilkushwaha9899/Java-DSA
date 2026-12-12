public class Detect_Capital {
    public boolean detectCapitalUse(String word) {
        if (word.equals(word.toLowerCase())) {
            return true;
        }
        if (word.equals(word.toUpperCase())) {
            return true;
        }
        char s = word.charAt(0);
        String s1 = word.substring(1);

        if (Character.isUpperCase(s) &&
                s1.equals(s1.toLowerCase())) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Detect_Capital dc = new Detect_Capital();
        String word = "FlaG";
        System.out.println(dc.detectCapitalUse(word));
    }
}
