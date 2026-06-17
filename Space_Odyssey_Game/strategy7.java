//Author =Abhisek Singh

import java.awt.*;

class strategy7 {
    int x = 10;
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

    public strategy7(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 5) {
            enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y + 100, this.x, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 630, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 330, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 430, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 530, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 630, this.asteroid)};
            this.starx = this.x + 100 + 25;
            this.stary = this.y + 200 + 100;
            this.shieldx = this.x + 325;
            this.shieldy = this.y + 200 + 100;
            this.boltx = this.x + 625;
            this.bolty = this.y + 200 + 100;
            this.len = 11;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y + 600, this.x, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 200, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 300, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 400, this.asteroid), new enemyobject("asteroid", this.y + 600, this.x + 630, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 100, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 330, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 430, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 530, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 630, this.asteroid)};
        this.starx = this.x + 100 + 25;
        this.stary = this.y + 200 + 100;
        this.shieldx = this.x + 325;
        this.shieldy = this.y + 200 + 100;
        this.boltx = this.x + 625;
        this.bolty = this.y + 200 + 100;
        this.len = 11;
        return s1;
    }
}

