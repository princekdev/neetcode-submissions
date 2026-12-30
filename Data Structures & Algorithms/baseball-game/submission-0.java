class Solution {
    public int calPoints(String[] operations) {
        java.util.List<Integer> record = new java.util.ArrayList<>();

        for (String op : operations) {
            int n = record.size();
            switch (op) {
                case "+":
                    record.add(record.get(n - 1) + record.get(n - 2));
                    break;
                case "D":
                    record.add(2 * record.get(n - 1));
                    break;
                case "C":
                    record.remove(n - 1);
                    break;
                default:
                    record.add(Integer.parseInt(op));
                    break;
            }
        }

        int total = 0;
        for (int score : record) {
            total += score;
        }
        return total;
    }
}