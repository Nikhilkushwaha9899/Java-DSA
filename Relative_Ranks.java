import java.util.Arrays;

public class Relative_Ranks {
    public int[] reverse(int score[]) {
        int l = 0;
        int r = score.length - 1;
        while (l < r) {
            int temp = score[l];
            score[l] = score[r];
            score[r] = temp;
            l++;
            r--;
        }
        return score;
    }

    public int findIndex(int[] score, int value) {
        for (int i = 0; i < score.length; i++) {
            if (score[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public String[] findRelativeRanks(int[] score) {
        int[] arr = score.clone();
        Arrays.sort(arr);
        reverse(arr);
        String[] res = new String[score.length];
        for (int i = 0; i < arr.length; i++) {
            int rank = i + 1;

            if (rank == 1) {
                res[findIndex(score, arr[i])] = "Gold Medal";
            } else if (rank == 2) {
                res[findIndex(score, arr[i])] = "Silver Medal";
            } else if (rank == 3) {
                res[findIndex(score, arr[i])] = "Bronze Medal";
            } else {
                res[findIndex(score, arr[i])] = String.valueOf(rank);
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Relative_Ranks rr=new Relative_Ranks();
        int[] score = new int[]{5, 4, 3, 2, 1};
        System.out.println(Arrays.toString(rr.findRelativeRanks(score)));
    }
}
