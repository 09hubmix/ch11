public class Duration {
    private int hours;
    private int minutes;
    private int seconds;
	private int totalSeconds;
	
    public Duration(int hours, int minutes, int seconds) {
        this.hours = hours + minutes/60;
        this.minutes = minutes%60 + seconds/60;
        this.seconds = seconds%60;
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
		int totalSeconds = 0;
		totalSeconds += hours * 60 * 60 + minutes * 60 + seconds;
		return totalSeconds;
	}
}
