public class Robot_return_origin {
    public boolean judgeCircle(String moves) {
        int ver = 0;
        int hor = 0;
        for (int i = 0; i < moves.length(); i++) {
            if (moves.charAt(i) == 'U') {
                ver += 1;
            }
            if (moves.charAt(i) == 'D') {
                ver -= 1;
            }
            if (moves.charAt(i) == 'R') {
                hor += 1;
            }
            if (moves.charAt(i) == 'L') {
                hor -= 1;
            }
        }
        return ver == 0 && hor == 0;
    }
    public static void main(String[] args) {
        Robot_return_origin rro=new Robot_return_origin();
        String moves="UU";
        System.out.println(rro.judgeCircle(moves));
    }
}
