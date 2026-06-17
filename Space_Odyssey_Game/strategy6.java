//Author =Abhisek Singh

import java.awt.*;

class strategy6 {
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

    public strategy6(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        enemyobject[] s1 = new enemyobject[]{new enemyobject("asteroid", this.y, this.x, this.asteroid), new enemyobject("asteroid", this.y, this.x + 100, this.asteroid), new enemyobject("enemy2", this.y, this.x + 200, this.enemy2), new enemyobject("enemy2", this.y, this.x + 300, this.enemy2), new enemyobject("enemy2", this.y, this.x + 400, this.enemy2), new enemyobject("asteroid", this.y, this.x + 500, this.asteroid), new enemyobject("asteroid", this.y, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 0, this.asteroid), new enemyobject("asteroid", this.y + 100, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 200, this.x + 0, this.asteroid), new enemyobject("asteroid", this.y + 200, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 300, this.x + 0, this.asteroid), new enemyobject("asteroid", this.y + 300, this.x + 600, this.asteroid), new enemyobject("asteroid", this.y + 400, this.x + 0, this.asteroid), new enemyobject("asteroid", this.y + 400, this.x + 600, this.asteroid)};
        this.len = 14;
        this.starx = this.x + 325;
        this.stary = this.y + 200 + 100;
        this.shieldx = this.x;
        this.shieldy = this.y + 500 + 50;
        this.boltx = this.x + 625;
        this.bolty = this.y + 500 + 50;
        return s1;
    }
}

