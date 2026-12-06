public class Largest_palindrome_product {
    public boolean ispalindrome(long res) {
        String str = Long.toString(res);
        return str.equals(new StringBuilder(str).reverse().toString());
    }
    public int largestPalindrome(int n) {
        long res = 0;
        if (n == 1)
            return 9;
        long max = (long) Math.pow(10, n) - 1;
        long min = (long) Math.pow(10, n - 1);
        for (long i = max; i >= min; i--) {
            for (long j = i; j >= min; j--) {
                long product = i * j;
                if (product <= res)
                    break;
                if (ispalindrome(product)) {
                    res = product;
                }
            }
        }
        return (int) (res % 1337);
    }
    public static void main(String[] args) {
        Largest_palindrome_product lpp=new Largest_palindrome_product();
        int n=5;
        System.out.println(lpp.largestPalindrome(n));
    }
}
