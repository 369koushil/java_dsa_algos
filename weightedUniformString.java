import java.util.*;

 class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = sc.nextInt();
        int[] queries = new int[n];
        for (int i = 0; i < n; i++) {
            queries[i] = sc.nextInt();
        }

        Set<Integer> weights = new HashSet<>();
        int currentWeight = 0;
        char prevChar = ' ';
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            int charWeight = currentChar - 'a' + 1;
            if (currentChar == prevChar) {
                currentWeight += charWeight;
            } else {
                currentWeight = charWeight;
            }
            weights.add(currentWeight);
            prevChar = currentChar;
        }

        for (int query : queries) {
            if (weights.contains(query)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        sc.close();
    }
}