import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

//An integer has sequential digits if and only if each digit in the number is one more than the previous digit.
//Return a sorted list of all the integers in the range [low, high] inclusive that have sequential digits.
class solve {
    public static void main(String args[]) {
        int low=1000;
        int high=13000;
        Solution sol=new Solution();
        sol.sequentialDigits(low,high);
        System.out.print(sol.sequentialDigits(low,high));
    }


static class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        String s = "123456789";
        for (int i = 0; i<=s.length(); i++) {
            for (int j = i+1;j<=s.length(); j++) {
                String sub=s.substring(i,j);
                int a = Integer.parseInt(sub);
                if (a > low && a < high) {
                    ans.add(a);
                }
            }
        }
        Collections.sort(ans);
        return ans;
        }
    }
}