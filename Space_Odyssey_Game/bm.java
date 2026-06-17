//Author =Abhisek Singh

import javax.sound.sampled.*;
import java.io.File;

class bm
        implements Runnable {
    int i = 0;
    AudioInputStream as;
    AudioFormat form;
    SourceDataLine audioLine;
    boolean start = false;
    int stop = 0;

    public bm(int a) {
        this.i = a;
        this.stop = 1200;
        File audiofile = a == 0 ? new File("Sound/level2.wav") : new File("Sound/level3.wav");
        if (!audiofile.exists()) {
            System.exit(0);
        }
        try {
            this.as = AudioSystem.getAudioInputStream(audiofile);
            this.form = this.as.getFormat();
            DataLine.Info in = new DataLine.Info(SourceDataLine.class, this.form);
            this.audioLine = (SourceDataLine) AudioSystem.getLine(in);
            this.audioLine.open(this.form);
            this.audioLine.start();
        } catch (Exception e) {
            // empty catch block
        }
    }

    @Override
    public void run() {
        do {
            if (this.stop <= 0) {
                if (this.start) {
                    try {
                        byte[] bytesBuffer = new byte[4096];
                        int bytesRead = -1;
                        bytesRead = this.as.read(bytesBuffer);
                        if (bytesRead < 0) {
                            this.reset();
                        }
                        this.audioLine.write(bytesBuffer, 0, bytesRead);
                    } catch (Exception e) {
                    }
                }
            } else if (this.start) {
                --this.stop;
            }
            try {
                Thread.sleep(1L);
            } catch (Exception e) {
            }
        } while (true);
    }

    public void reset() {
        File audiofile = this.i == 0 ? new File("Sound/level2.wav") : new File("Sound/level3.wav");
        try {
            this.as = AudioSystem.getAudioInputStream(audiofile);
            this.form = this.as.getFormat();
            DataLine.Info in = new DataLine.Info(SourceDataLine.class, this.form);
            this.audioLine = (SourceDataLine) AudioSystem.getLine(in);
            this.audioLine.open(this.form);
            this.audioLine.start();
        } catch (Exception e) {
            // empty catch block
        }
    }
}

