class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, List<String>> adj = new HashMap<>();
        Map<String, Integer> indeg = new HashMap<>();

        for (int i = 0; i < recipes.length; i++) {
            String r = recipes[i];
            indeg.put(r, ingredients.get(i).size());
            for (String item : ingredients.get(i)) {
                adj.computeIfAbsent(item, k -> new ArrayList<>()).add(r);
            }
        }

        Queue<String> q = new LinkedList<>();
        for (String s : supplies) {
            q.add(s);
        }

        List<String> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            String curr = q.poll();
            if (!adj.containsKey(curr)) continue;

            for (String next : adj.get(curr)) {
                indeg.put(next, indeg.get(next) - 1);
                if (indeg.get(next) == 0) {
                    ans.add(next);
                    q.add(next);
                }
            }
        }

        return ans;
    }
}