package DSA;

import java.util.*;

public class LongestSubStrNoRep {
    public static void main(String[] args) {
        //String string = "abcabcbb"; //abc
        //String string = "bbbbb";
        String string = "pwwkew";
        //String string = "";
        longestSubString(string);
    }

    public static void longestSubString(String string) {
        if (string.length() == 0) System.out.println("No longest substring exists");
        else {
            Set<Character> hSet = new HashSet<>();
            int i = 0, j = 0, length = 0, max = 0;
            String subString = "";
            while (i < string.length()) {
                if (!hSet.contains(string.charAt(i))) {
                    hSet.add(string.charAt(i));
                    i++;
                } else {
                    hSet.remove(string.charAt(j));
                    j++;
                    if (string.substring(j, i + 1).length() > subString.length()) {
                        subString = String.valueOf(string.substring(j, i + 1));
                    }
                    length = i - j + 1;
                    max = Math.max(max, length);
                }
            }
            System.out.println("Longest substring with no repeating characters is " + subString + " with length " + max);
        }
    }
}
