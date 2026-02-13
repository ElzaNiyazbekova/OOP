public class Time {
    private int hour;
    private int minute;
    private int second;

    public Time(int hour, int minute, int second) {
        if(hour < 0 || hour >= 24 || minute < 0 || minute >= 60 || second < 0 || second >= 60) {
            throw new IllegalArgumentException("Invalid time");
        }
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public String toUniversal() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toStandard() {
        int stdHour;
        String ampm;
        if (hour % 12 == 0) {
            stdHour = 12;
        } else {
            stdHour = hour % 12;
        }

        // Определяем AM или PM
        if (hour >= 12) {
            ampm = "PM";
        } else {
            ampm = "AM";
        }
        return String.format("%02d:%02d:%02d %s", stdHour, minute, second, ampm);
    }

    public void add(Time t) {
        int totalSeconds = this.second + t.second;
        int extraMinutes = totalSeconds / 60;
        this.second = totalSeconds % 60;

        int totalMinutes = this.minute + t.minute + extraMinutes;
        int extraHours = totalMinutes / 60;
        this.minute = totalMinutes % 60;

        this.hour = (this.hour + t.hour + extraHours) % 24;
    }

    public static void main(String[] args) {
        Time t1 = new Time(23, 5, 6);
        Time t2 = new Time(4, 24, 33);
        t1.add(t2); 
        System.out.println(t1.toUniversal()); 
        System.out.println(t1.toStandard());  
        }
}
