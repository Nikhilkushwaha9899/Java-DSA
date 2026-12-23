import java.util.*;

public class Baseball_game {
     public int calPoints(String[] operations) {
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("C")) {
                l.remove(l.size() - 1);
            } else if (operations[i].equals("D")) {
                l.add(l.get(l.size() - 1) * 2);
            } else if (operations[i].equals("+")) {
                l.add(l.get(l.size() - 1) + l.get(l.size() - 2));
            } else {
                l.add(Integer.parseInt(operations[i]));
            }
        }
        int sum = 0;
        for (int i : l) {
            sum += i;
        }
        return sum;
    }
    public static void main(String[] args) {
        Baseball_game bg=new Baseball_game();
        String[] operations = { "1","C" };
        System.out.println(bg.calPoints(operations));
    }
}
