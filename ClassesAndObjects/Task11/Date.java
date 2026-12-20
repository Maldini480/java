public class Date implements Comparable<Date> {
    private static final String[] MONTH_NAMES = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    private static final String[] DAY_NAMES = {
        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    };

    private int day;
    private int month;
    private int year;

    // default constructor: 1 January 2000
    public Date() {
        this(1, 1, 2000);
    }

    // the object can be created with any values; use isValidDate() to check it
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(Date other) {
        this(other.day, other.month, other.year);
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    private static int daysInMonth(int month, int year) {
        switch (month) {
            case 2:
                return isLeapYear(year) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    private static boolean isValid(int d, int m, int y) {
        if (y < 1 || y > 9999) {
            return false;
        }
        if (m < 1 || m > 12) {
            return false;
        }
        return d >= 1 && d <= daysInMonth(m, y);
    }

    public boolean isValidDate() {
        return isValid(day, month, year);
    }

    // updates the date only if the new values are valid
    public boolean updateDate(int d, int m, int y) {
        if (!isValid(d, m, y)) {
            System.out.println("Error: cannot update, " + d + "/" + m + "/" + y + " is not a valid date");
            return false;
        }
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
    }

    private void requireValid() {
        if (!isValidDate()) {
            throw new IllegalStateException("Invalid date: " + day + "/" + month + "/" + year);
        }
    }

    // number of days since 1970-01-01 (proleptic Gregorian calendar)
    private long toEpochDay() {
        long y = year;
        long m = month;
        if (m <= 2) {
            y--;
        }
        long era = Math.floorDiv(y, 400);
        long yoe = y - era * 400;
        long mp = (m + 9) % 12;
        long doy = (153 * mp + 2) / 5 + day - 1;
        long doe = yoe * 365 + yoe / 4 - yoe / 100 + doy;
        return era * 146097 + doe - 719468;
    }

    public String getDayOfWeek() {
        requireValid();
        // 1970-01-01 was a Thursday (index 3 when Monday = 0)
        int index = (int) Math.floorMod(toEpochDay() + 3, 7L);
        return DAY_NAMES[index];
    }

    // number of days between the two dates (always non-negative)
    public long calculateDifference(Date otherDate) {
        requireValid();
        otherDate.requireValid();
        return Math.abs(toEpochDay() - otherDate.toEpochDay());
    }

    public void printDate() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (!isValidDate()) {
            return "Invalid date (" + day + "/" + month + "/" + year + ")";
        }
        return MONTH_NAMES[month - 1] + " " + day + ", " + year;
    }

    // ascending order: first by year, then by month, then by day
    @Override
    public int compareTo(Date other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }
        if (month != other.month) {
            return Integer.compare(month, other.month);
        }
        return Integer.compare(day, other.day);
    }
}
