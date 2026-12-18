class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> arr = new ArrayList<>();
        long val = 1;
        arr.add(1);
        for(int j = 0; j < rowIndex; j++) {
            val = val * (rowIndex - j) / (j + 1);
            arr.add((int) val);
        }
        return arr;
    }
}