//Author =Abhisek Singh

import java.awt.*;

class strategy5 {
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

    public strategy5(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 5) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("enemy3", this.y, this.x, this.enemy4), new enemyobject("enemy3", this.y + 200, this.x + 100, this.enemy3), new enemyobject("enemy3", this.y + 400, this.x + 200, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 300, this.enemy3), new enemyobject("enemy3", this.y + 400, this.x + 400, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 500, this.enemy3), new enemyobject("enemy3", this.y, this.x + 600, this.enemy3)};
            this.starx = this.x + 325;
            this.stary = this.y + 200 + 100;
            this.shieldx = this.x;
            this.shieldy = this.y + 500;
            this.boltx = this.x + 625;
            this.bolty = this.y + 500;
            this.len = 6;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[]{new enemyobject("enemy3", this.y + 400, this.x, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 100, this.enemy3), new enemyobject("enemy3", this.y, this.x + 200, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 300, this.enemy3), new enemyobject("enemy3", this.y, this.x + 400, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 500, this.enemy3), new enemyobject("enemy3", this.y + 400, this.x + 600, this.enemy3)};
        this.starx = this.x + 325;
        this.len = 6;
        this.stary = this.y + 200 + 100;
        this.shieldx = this.x;
        this.shieldy = this.y + 500;
        this.boltx = this.x + 625;
        this.bolty = this.y + 500;
        return s1;
    }
}

