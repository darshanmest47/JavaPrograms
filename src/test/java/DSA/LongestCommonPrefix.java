package DSA;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] arr = {"flower", "flaw", "flame", "fl", "water"};
        longestCommonPrefix(arr);
    }

    public static void longestCommonPrefix(String[] arr) {
        if (arr.length == 0) System.out.println("Longest common prefix doesn't exist");
        else if (arr.length == 1) System.out.println("Longest common prefix is " + arr[0]);
        else {
            String prefix = arr[0];
            for (int i = 1; i < arr.length; i++) {
                while (arr[i].indexOf(prefix) != 0) {
                    prefix = prefix.substring(0, prefix.length() - 1);
                }
            }
            System.out.println(prefix.length() > 0 ? "longest common prefix is " + prefix : "Longest common prefix doesn't exists");
        }
    }
}
