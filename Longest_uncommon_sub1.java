import java.util.*;

public class Longest_uncommon_sub1 {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        }
        return Math.max(a.length(), b.length());
    }

    public static void main(String[] args) {
        Longest_uncommon_sub1 lus = new Longest_uncommon_sub1();
        String a = "aaa";
        String b = "aaa";
        System.out.println(lus.findLUSlength(a, b));
    }
}
