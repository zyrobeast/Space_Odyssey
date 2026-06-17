//Author =Abhisek Singh

import java.awt.*;

class strategy2 {
    int x = 0;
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

    public strategy2(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 5) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y, this.x + 480, this.asteroid), new enemyobject("asteroid", this.y, this.x + 580, this.asteroid), new enemyobject("asteroid", this.y, this.x + 680, this.asteroid), new enemyobject("enemy4", this.y + 100, this.x, this.enemy4), new enemyobject("asteroid", this.y + 100, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 480, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 580, this.asteroid), new enemyobject("enemy4", this.y + 100, this.x + 680, this.enemy4), new enemyobject("enemy3", this.y + 200, this.x + 100, this.enemy3), new enemyobject("asteroid", this.y + 200, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 200, this.x + 480, this.asteroid), new enemyobject("enemy3", this.y + 200, this.x + 580, this.enemy3), new enemyobject("enemy2", this.y + 300, this.x + 200, this.enemy2), new enemyobject("enemy2", this.y + 300, this.x + 480, this.enemy2), new enemyobject("enemy1", this.y + 400, this.x + 340, this.enemy1)};
            this.starx = this.x + 365;
            this.stary = this.y + 400 + 100 + 50;
            this.shieldx = this.x + 225;
            this.shieldy = this.y + 300 + 100 + 50;
            this.boltx = this.x + 505;
            this.bolty = this.y + 300 + 100 + 50;
            this.len = 18;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y, this.x + 200, this.asteroid), new enemyobject("enemy1", this.y, this.x + 340, this.enemy1), new enemyobject("asteroid", this.y, this.x + 480, this.asteroid), new enemyobject("asteroid", this.y, this.x + 580, this.asteroid), new enemyobject("asteroid", this.y, this.x + 680, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 100, this.asteroid), new enemyobject("enemy2", this.y + 100, this.x + 200, this.enemy2), new enemyobject("enemy2", this.y + 100, this.x + 480, this.enemy2), new enemyobject("asteroid", this.y + 100, this.x + 580, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 680, this.asteroid), new enemyobject("asteroid", this.y + 200, this.x, this.asteroid), new enemyobject("enemy3", this.y + 200, this.x + 100, this.enemy3), new enemyobject("enemy3", this.y + 200, this.x + 580, this.enemy3), new enemyobject("asteroid", this.y + 200, this.x + 680, this.asteroid), new enemyobject("enemy4", this.y + 300, this.x, this.enemy4), new enemyobject("enemy4", this.y + 300, this.x + 680, this.enemy4)};
        this.starx = this.x + 365;
        this.stary = this.y + 400 + 100;
        this.shieldx = this.x + 225;
        this.shieldy = this.y + 300 + 100;
        this.boltx = this.x + 505;
        this.bolty = this.y + 300 + 100;
        this.len = 18;
        return s1;
    }
}

