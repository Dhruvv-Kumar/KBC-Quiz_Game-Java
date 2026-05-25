package kbc;

import java.awt.Label;

public class TimerThread extends Thread {

    int time = 30;
    boolean running = true;
    Label label;
    QuizScreen screen;

    public TimerThread(Label l, QuizScreen s) {
        label = l;
        screen = s;
    }

    public void run() {
        try {
            while (running) {
                label.setText("Time: " + time);
                Thread.sleep(1000);
                time--;

                if (time < 0) {
                    screen.timeUp();
                    break;
                }
            }
        } catch (Exception e) {}
    }

    public void reset() {
        time = 30;
        running = true;
    }

    public void stopTimer() {
        running = false;
    }
}