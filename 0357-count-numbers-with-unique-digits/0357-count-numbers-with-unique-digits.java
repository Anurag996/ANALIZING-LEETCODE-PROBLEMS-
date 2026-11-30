class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;

        int count = 10;       // 0–9
        int unique = 9;       // Choices for the first digit
        int available = 9;    // Choices for each next digit

        for (int digits = 2; digits <= n && digits <= 10; digits++) {
            unique *= available;
            count += unique;
            available--;
        }

        return count;
    }
}