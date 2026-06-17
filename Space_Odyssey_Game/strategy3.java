//Author =Abhisek Singh

import java.awt.*;

class strategy3 {
    int x = 40;
    int y;
    int boltx;
    int bolty;
    int shieldx;
    int shieldy;
    int starx;
    int stary;
    int len;
    Image asteroid;
    Image enemy1;
    Image enemy2;
    Image enemy3;
    Image enemy4;

    public strategy3(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 5) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("enemy4", this.y, this.x, this.enemy4), new enemyobject("enemy4", this.y + 100, this.x + 100, this.enemy4), new enemyobject("enemy4", this.y + 200, this.x + 200, this.enemy4), new enemyobject("enemy4", this.y + 300, this.x + 300, this.enemy4), new enemyobject("enemy4", this.y + 400, this.x + 400, this.enemy4), new enemyobject("enemy4", this.y + 500, this.x + 500, this.enemy4), new enemyobject("enemy4", this.y + 600, this.x + 600, this.enemy4)};
            this.starx = this.x + 325;
            this.stary = this.y + 400;
            this.shieldx = this.x;
            this.shieldy = this.y + 300 + 100;
            this.boltx = this.x + 425;
            this.bolty = this.y + 300 + 100 + 50 + 50;
            this.len = 6;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[]{new enemyobject("enemy4", this.y + 600, this.x, this.enemy4), new enemyobject("enemy4", this.y + 500, this.x + 100, this.enemy4), new enemyobject("enemy4", this.y + 400, this.x + 200, this.enemy4), new enemyobject("enemy4", this.y + 300, this.x + 300, this.enemy4), new enemyobject("enemy4", this.y + 200, this.x + 400, this.enemy4), new enemyobject("enemy4", this.y + 100, this.x + 500, this.enemy4), new enemyobject("enemy4", this.y, this.x + 600, this.enemy4)};
        this.starx = this.x + 325;
        this.stary = this.y + 400;
        this.shieldx = this.x + 625;
        this.shieldy = this.y + 300 + 100;
        this.boltx = this.x + 425;
        this.bolty = this.y + 300 + 100 + 50 + 50;
        this.len = 6;
        return s1;
    }
}

