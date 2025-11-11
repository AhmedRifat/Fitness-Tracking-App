package com.example.fitness_app;

public class SleepThread  {

    public interface SleepListener {
        void onSleepTimeUpdated(long sleepDurationMillis);
    }

    private Thread sleepThread;
    private boolean tracking = false;
    private long sleepStartTime = 0L;
    private SleepListener listener;

    public SleepThread(SleepListener listener) {
        this.listener = listener;
    }

    public void startTracking() {
        if (tracking) return;

        tracking = true;
        sleepStartTime = System.currentTimeMillis();

        sleepThread = new Thread(() -> {
            try {
                while (tracking) {
                    long now = System.currentTimeMillis();
                    long sleepDuration = now - sleepStartTime;

                    if (listener != null) {
                        listener.onSleepTimeUpdated(sleepDuration);
                    }

                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        sleepThread.start();
    }

    public void stopTracking() {
        tracking = false;
        if (sleepThread != null && sleepThread.isAlive()) {
            sleepThread.interrupt();
        }
    }
}