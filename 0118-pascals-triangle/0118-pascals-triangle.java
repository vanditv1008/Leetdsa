class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> arr = new ArrayList<>();

        for(int i = 0; i < numRows; i++) {
            ArrayList<Integer> result = new ArrayList<>();

            for(int j = 0; j <= i; j++) {
                if(j == 0 || j == i) {
                    result.add(1);
                }
                else {
                    result.add(arr.get(i-1).get(j-1)
                             + arr.get(i-1).get(j));
                }
            }

            arr.add(result);
        }

        return arr;
    }
}