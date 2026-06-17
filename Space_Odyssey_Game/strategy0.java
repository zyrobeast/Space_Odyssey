//Author =Abhisek Singh

import java.awt.*;

class strategy0 {
    int x = 40;
    int y;
    Image asteroid;
    Image enemy1;
    Image enemy2;
    Image enemy3;
    Image enemy4;
    int boltx;
    int bolty;
    int shieldx;
    int shieldy;
    int starx;
    int stary;
    int len;

    public strategy0(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 3) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
            this.starx = 50;
            this.stary = this.y + 250 + 150;
            this.shieldx = 50;
            this.shieldy = this.y + 500 + 150;
            this.boltx = 50;
            this.bolty = this.y + 150;
            this.len = 14;
            return s1;
        }
        if (a < 6) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
            this.starx = 50;
            this.stary = this.y + 250 + 150;
            this.shieldx = 50;
            this.shieldy = this.y + 500 + 150;
            this.boltx = 50;
            this.bolty = this.y + 150;
            this.len = 14;
            return s1;
        }
        if (a == 6) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
            this.starx = this.x + 50;
            this.stary = this.y + 250 + 150;
            this.shieldx = this.x + 0 + 50;
            this.shieldy = this.y + 500 + 150;
            this.boltx = this.x + 0 + 50;
            this.bolty = this.y + 150;
            this.len = 14;
            return s1;
        }
        if (a == 7) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
            this.starx = this.x + 100 + 50;
            this.stary = this.y + 250 + 150;
            this.shieldx = this.x + 0 + 100 + 50;
            this.shieldy = this.y + 500 + 150;
            this.boltx = this.x + 0 + 100 + 50;
            this.bolty = this.y + 150;
            this.len = 14;
            return s1;
        }
        if (a == 8) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
            this.starx = this.x + 200 + 50;
            this.stary = this.y + 250 + 150;
            this.shieldx = this.x + 0 + 200 + 50;
            this.shieldy = this.y + 500 + 150;
            this.boltx = this.x + 0 + 200 + 50;
            this.bolty = this.y + 150;
            this.len = 14;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 250, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 500, this.x + 600, this.asteroid)};
        this.starx = this.x + 300 + 50;
        this.stary = this.y + 250 + 150;
        this.shieldx = this.x + 0 + 300 + 50;
        this.shieldy = this.y + 500 + 150;
        this.boltx = this.x + 0 + 300 + 50;
        this.bolty = this.y + 150;
        this.len = 14;
        return s1;
    }
}

