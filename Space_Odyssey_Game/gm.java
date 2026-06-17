//Author =Abhisek Singh

import java.applet.AudioClip;

class gm
        implements Runnable {
    AudioClip clip;
    boolean play;

    gm() {
    }

    @Override
    public void run() {
        do {
            if (this.play) {
                this.clip.play();
                this.play = false;
            }
            try {
                Thread.sleep(1L);
            } catch (Exception e) {
            }
        } while (true);
    }

    public void play() {
        this.play = true;
    }
}

