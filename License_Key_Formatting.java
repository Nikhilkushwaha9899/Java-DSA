public class License_Key_Formatting {
    public String licenseKeyFormatting(String s, int k) {
        s = s.replace("-", "").toUpperCase();
        String res = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            res = s.charAt(i) + res;
            if ((s.length() - i) % k == 0 && i != 0) {
                res = "-" + res;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        License_Key_Formatting lkf = new License_Key_Formatting();
        String s = "5F3Z-2e-9-w";
        int k = 4;
        System.out.println(lkf.licenseKeyFormatting(s, k));
    }
}
