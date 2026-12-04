
class Solution {
    public String frequencySort(String s) {

        List<Character>[] bucket = new List[s.length() + 1];

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char key : map.keySet()) {

            int feq = map.get(key);

            if (bucket[feq] == null) {
                bucket[feq] = new ArrayList<>();
            }

            bucket[feq].add(key);
        }

        List<Character> ans = new ArrayList<>();

        for (int i = bucket.length - 1; i >= 0; i--) {

            if (bucket[i] != null) {

                for (char value : bucket[i]) {

                    for (int j = 0; j < i; j++) {
                        ans.add(value);
                    }

                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (char ch : ans) {
            result.append(ch);
        }

        return result.toString();
    }
}
