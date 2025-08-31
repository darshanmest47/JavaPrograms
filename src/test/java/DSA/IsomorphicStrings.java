package DSA;

import java.util.*;

public class IsomorphicStrings {
    public static void main(String[] args) {
        String s = "foo", t = "bar";
        System.out.println(areIsomorphic(s,t)?"Isomorphic":"Not Isomorphic");

    }

    public static boolean areIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        else {
            Map<Character, Character> sToTMap = new HashMap<>();
            Map<Character, Character> tToSMap = new HashMap<>();
            boolean flag = true;
            for (int i = 0; i < s.length(); i++) {
                if (sToTMap.containsKey(s.charAt(i))) {
                    if (sToTMap.get(s.charAt(i)) == t.charAt(i)) {
                        flag = true;
                    } else {
                        flag = false;
                        break;
                    }
                } else {
                    sToTMap.put(s.charAt(i), t.charAt(i));
                }

                if (tToSMap.containsKey(t.charAt(i))) {
                    if (tToSMap.get(t.charAt(i)) == s.charAt(i)) {
                        flag = true;
                    } else {
                        flag = false;
                        break;
                    }
                } else {
                    tToSMap.put(t.charAt(i), s.charAt(i));
                }
            }
            return flag;

        }
    }
}
