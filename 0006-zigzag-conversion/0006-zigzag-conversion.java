class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || s.length() <= numRows)
        return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for(int i = 0; i < numRows; i++){
            rows[i] = new StringBuilder();
        }
        int row = 0;
        boolean downward = true;
        for(char ch : s.toCharArray()){
            rows[row].append(ch);
            if(row == 0) downward = true;
            else if(row == numRows - 1) downward = false;
            row += downward ? 1 : -1; 
        }

        StringBuilder result = new StringBuilder();
        for(StringBuilder sb : rows) {
            result.append(sb);
        }
        return result.toString();
    }
}