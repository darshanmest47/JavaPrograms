package DSA;

public class Anagram {
    public static void main(String[] args) {
        String string1 = "Darshan", string2 = "arshanl";
        System.out.println(areAnagrams(string1.toLowerCase(), string2.toLowerCase()) ? "Anagram" : "Not Anagram");
    }

    public static boolean areAnagrams(String string1, String string2) {
        if (string1.length() != string2.length()) return false;
        else {
            int[] arr = new int[26];
            boolean flag = true;
            for (int i = 0; i < string1.length(); i++) {
                arr[string1.charAt(i) - 'a']++;
                arr[string2.charAt(i) - 'a']--;
            }

            for (int num : arr) {
                if (num != 0) {
                    flag = false;
                    break;
                }
            }

            return flag;
        }
    }
}
