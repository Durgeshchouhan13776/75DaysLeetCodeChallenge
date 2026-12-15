
class Solution {

    static int minrow, mincol, maxrow, maxcol;

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean[][] vis = new boolean[m][n];

        List<int[]> ans = new ArrayList<>();

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                if(land[i][j] == 1 && vis[i][j] == false) {

                    minrow = i;
                    mincol = j;
                    maxrow = i;
                    maxcol = j;

                    dfs(i, j, land, vis);

                    ans.add(new int[]{
                        minrow, mincol, maxrow, maxcol
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    public void dfs(int i, int j, int[][] land, boolean[][] vis) {

        int m = land.length;
        int n = land[0].length;

        vis[i][j] = true;

        minrow = Math.min(minrow, i);
        mincol = Math.min(mincol, j);

        maxrow = Math.max(maxrow, i);
        maxcol = Math.max(maxcol, j);

        if(i - 1 >= 0 && land[i - 1][j] == 1 && !vis[i - 1][j])
            dfs(i - 1, j, land, vis);

        if(i + 1 < m && land[i + 1][j] == 1 && !vis[i + 1][j])
            dfs(i + 1, j, land, vis);

        if(j + 1 < n && land[i][j + 1] == 1 && !vis[i][j + 1])
            dfs(i, j + 1, land, vis);

        if(j - 1 >= 0 && land[i][j - 1] == 1 && !vis[i][j - 1])
            dfs(i, j - 1, land, vis);
    }
}
