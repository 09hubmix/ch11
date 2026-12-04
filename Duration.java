public class Duration {
    private int hours;
    private int minutes;
    private int seconds;
	private int totalSeconds;
	
    public Duration(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        seconds = seconds%60;
        
    }

    public int getHours() {
        return hours;
    }
    public int getMinutes() {
        return minutes;
    }
    public int getSeconds() {
        return seconds;
    }
    
    public int getTotalSeconds() {
		return totalSeconds;
	}
