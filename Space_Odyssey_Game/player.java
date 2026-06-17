//Author =Abhisek Singh

import java.awt.*;

public class player
        implements Runnable {
    int x = 440;
    int y = 600;
    Image player1;
    int lvl = 0;
    int k = 0;
    int count = 0;
    int hp = 500;
    int hr = 200;
    int damage = 100;
    boolean shield;
    int shieldcount;

    public player(Image a) {
        this.player1 = a;
    }

    @Override
    public void run() {
        do {
            try {
                Thread.sleep(10);
            } catch (Exception e) {
            }
        } while (true);
    }

    public playershots createshot() {
        if (this.count > 0) {
            --this.count;
        }
        if (this.k == 0 && this.count == 0) {
            this.k = 1;
            this.count = 20;
            return new playershots(this.x + 30, this.y - 15);
        }
        if (this.count == 0 && this.k == 1) {
            this.k = 0;
            this.count = 20;
            return new playershots(this.x + 60, this.y - 15);
        }
        return null;
    }

    public void healthrestore() {
        if (this.hr == 0 && this.hp < 500) {
            this.hp += 10;
            this.hr = 200;
        } else if (this.hr > 0) {
            --this.hr;
        }
    }

    public void ini() {
        this.x = 440;
        this.y = 600;
        this.shield = true;
        this.hp = 500;
        this.shieldcount = 600;
    }

    public boolean sc() {
        --this.shieldcount;
        if (this.shieldcount <= 0) {
            this.shieldcount = 0;
            return false;
        }
        return true;
    }
}

