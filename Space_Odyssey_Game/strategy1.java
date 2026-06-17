//Author =Abhisek Singh

import java.awt.*;

class strategy1 {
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

    public strategy1(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 5) {
            enemyobject[] s1 = new enemyobject[10];
            s1[0] = new enemyobject("enemy1", this.y, this.x + 40, this.enemy1);
            s1[0].shoot = false;
            s1[1] = new enemyobject("enemy2", this.y, this.x + 240, this.enemy2);
            s1[1].shoot = false;
            s1[2] = new enemyobject("enemy2", this.y, this.x + 440, this.enemy2);
            s1[2].shoot = false;
            s1[3] = new enemyobject("enemy1", this.y, this.x + 640, this.enemy1);
            s1[3].shoot = false;
            s1[4] = new enemyobject("enemy3", this.y + 150, this.x + 140, this.enemy3);
            s1[4].shoot = false;
            s1[5] = new enemyobject("enemy3", this.y + 150, this.x + 340, this.enemy3);
            s1[5].shoot = false;
            s1[6] = new enemyobject("enemy3", this.y + 150, this.x + 540, this.enemy3);
            s1[6].shoot = false;
            s1[7] = new enemyobject("enemy4", this.y + 300, this.x + 240, this.enemy4);
            s1[7].shoot = false;
            s1[8] = new enemyobject("enemy4", this.y + 300, this.x + 440, this.enemy4);
            s1[8].shoot = false;
            s1[9] = new enemyobject("enemy1", this.y + 450, this.x + 340, this.enemy1);
            s1[9].shoot = false;
            this.starx = this.x;
            this.stary = this.y + 400 + 100 + 50;
            this.shieldx = this.x + 350;
            this.shieldy = this.y + 400 + 100 + 50;
            this.boltx = this.x + 600;
            this.bolty = this.y + 400 + 100 + 50;
            this.len = 9;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[10];
        s1[0] = new enemyobject("enemy1", this.y + 450, this.x + 40, this.enemy1);
        s1[0].shoot = false;
        s1[1] = new enemyobject("enemy2", this.y + 450, this.x + 240, this.enemy2);
        s1[1].shoot = false;
        s1[2] = new enemyobject("enemy2", this.y + 450, this.x + 440, this.enemy2);
        s1[2].shoot = false;
        s1[3] = new enemyobject("enemy1", this.y + 450, this.x + 640, this.enemy1);
        s1[3].shoot = false;
        s1[4] = new enemyobject("enemy3", this.y + 300, this.x + 140, this.enemy3);
        s1[4].shoot = false;
        s1[5] = new enemyobject("enemy3", this.y + 300, this.x + 340, this.enemy3);
        s1[5].shoot = false;
        s1[6] = new enemyobject("enemy3", this.y + 300, this.x + 540, this.enemy3);
        s1[6].shoot = false;
        s1[7] = new enemyobject("enemy4", this.y + 150, this.x + 240, this.enemy4);
        s1[7].shoot = false;
        s1[8] = new enemyobject("enemy4", this.y + 150, this.x + 440, this.enemy4);
        s1[8].shoot = false;
        s1[9] = new enemyobject("enemy1", this.y, this.x + 340, this.enemy1);
        s1[9].shoot = false;
        this.starx = this.x;
        this.stary = this.y + 400 + 100 + 50;
        this.shieldx = this.x + 350;
        this.shieldy = this.y + 400 + 100 + 50;
        this.boltx = this.x + 600;
        this.bolty = this.y + 400 + 100 + 50;
        this.len = 9;
        return s1;
    }
}

