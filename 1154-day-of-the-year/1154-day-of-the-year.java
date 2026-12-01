class Solution {
    public int dayOfYear(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int days = Integer.parseInt(date.substring(8, 10));

        int[] daysBefore = {0, 0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};

        boolean isLeap = year % 4 == 0 && year % 100 != 0 || year % 400 == 0;

        int result = daysBefore[month] + days;

        return isLeap && month > 2 ? result + 1 : result;
    }
}