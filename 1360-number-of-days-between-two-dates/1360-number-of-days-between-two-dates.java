class Solution {

    public static boolean isLeap(int n) {
        return (n % 4 == 0 && n % 100 != 0) || (n % 400 == 0);

    }

    public static int daysFromEpoch(String date) {
        int day = Integer.parseInt(date.substring(8));
        int month = Integer.parseInt(date.substring(5, 7));
        int year = Integer.parseInt(date.substring(0, 4));

        int[] months = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int total = 0;

        for(int y = 1971; y < year; y++) {
            total += isLeap(y) ? 366 : 365;
        }

        for(int m = 1; m < month; m++) {
            total += months[m];
            if(m == 2 && isLeap(year)) {
                total += 1;
            }
        }

        total += day;

        return total;
    }

    public int daysBetweenDates(String date1, String date2) {
        return Math.abs(daysFromEpoch(date1) - daysFromEpoch(date2));
    }
}