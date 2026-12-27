class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] state = new boolean[101];
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);
            state[bulb] = !state[bulb];
        }

        for(int i = 1; i <= 100; i++) {
            if(state[i] == true) {
                ans.add(i);
            }
        }

        return ans;
    }
}