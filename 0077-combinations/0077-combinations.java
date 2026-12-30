class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(1, n, k, curr, ans);
        return ans;
    }

    public void solve(int start, int n, int k,
            List<Integer> curr,
            List<List<Integer>> ans) {
        if (curr.size() == k) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i <= n; i++) {
            curr.add(i);
            solve(i + 1, n, k, curr, ans);
            curr.remove(curr.size() - 1);
        }
    }
}