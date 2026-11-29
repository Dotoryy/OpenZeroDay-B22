package store.intent.zerodevelop.util;

public class Timer {
    public long lastMS;

    public boolean hasTimeElapsed(int ms, boolean reset) {
        boolean elapsed;
        long currentTime = this.getCurrentTime();
        if (this.lastMS == 0L) {
            this.lastMS = currentTime;
        }
        boolean enabled = elapsed = currentTime - this.lastMS > (long)ms;
        if (elapsed && reset) {
            this.reset();
        }
        return elapsed;
    }

    public long getCurrentTime() {
        return System.nanoTime() / 1000000L;
    }

    public long getElapsedTime() {
        return this.getCurrentTime() - this.lastMS;
    }

    public void reset() {
        this.lastMS = this.getCurrentTime();
    }
}

