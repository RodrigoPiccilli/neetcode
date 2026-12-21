class Solution {
    public String minWindow(String s, String t) {

        if(t.length() > s.length()) {
            return "";
        }

        int l = 0;
        int resLen = s.length() + 1;
        int[] res = new int[] {-1, -1};

        Map<Character, Integer> target = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for(char c : t.toCharArray()) {

            if(!target.containsKey(c)) {
                target.put(c, 0);
            }

            target.put(c, target.get(c) + 1);

        }

        int have = 0;
        int need = target.size();

        for(int r = 0; r < s.length(); r++) {

            char c = s.charAt(r);

            if(target.containsKey(c)) {

                if(!window.containsKey(c)) {
                    window.put(c, 0);
                }

                window.put(c, window.get(c)+ 1);

                if(window.get(c).equals(target.get(c))) {
                    have++;
                }

            }

            while(have == need) {

                char lc = s.charAt(l);

                if(r - l + 1 <= resLen) {
                    resLen = r - l + 1;
                    res[0] = l;
                    res[1] = r;
                }

                if(target.containsKey(lc)) {

                    window.put(lc, window.get(lc) - 1);

                    if(window.get(lc) < target.get(lc)) {
                        have--;
                    }

                }

                l++;

            }

        }

        if(res[0] == -1) {
            return "";
        }
        
        return s.substring(res[0], res[1] + 1);
    }
}
