public class Reverse_String2 {
    public String reverseStr(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0;
        while (i < sb.length()) {
            int end = Math.min(i + k, sb.length());
            StringBuilder temp = new StringBuilder(sb.substring(i, end));
            temp.reverse();
            sb.replace(i, end, temp.toString());
            i += 2 * k;
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Reverse_String2 rs2=new Reverse_String2();
        String s = "abcdefg";
        int k = 2;
        System.out.println(rs2.reverseStr(s, k));
    }
}
