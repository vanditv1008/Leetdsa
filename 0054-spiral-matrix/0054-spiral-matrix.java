class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length - 1;
        int n = matrix[0].length - 1;

        int sr = 0;
        int er = m;
        int sc = 0;
        int ec = n;

        ArrayList<Integer> arr = new ArrayList<>();

        while (sr <= er && sc <= ec) {

            // Top
            for (int i = sc; i <= ec; i++) {
                arr.add(matrix[sr][i]);
            }

            // Right
            for (int i = sr + 1; i <= er; i++) {
                arr.add(matrix[i][ec]);
            }

            // Bottom
            if (sr < er) {
                for (int i = ec - 1; i >= sc; i--) {
                    arr.add(matrix[er][i]);
                }
            }

            // Left
            if (sc < ec) {
                for (int i = er - 1; i > sr; i--) {
                    arr.add(matrix[i][sc]);
                }
            }

            sr++;
            sc++;
            er--;
            ec--;
        }

        return arr;
    }
}