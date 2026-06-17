//Author =Abhisek Singh

import java.awt.*;

class strategy8 {
    int x = 40;
    int y;
    Image asteroid;
    Image enemy1;
    Image enemy2;
    Image enemy3;
    Image enemy4;
    int len;

    public strategy8(Image i, Image j, Image k, Image l, Image m) {
        this.asteroid = i;
        this.enemy1 = j;
        this.enemy2 = k;
        this.enemy3 = l;
        this.enemy4 = m;
    }

    public enemyobject[] create() {
        int a = (int) (Math.random() * 10.0);
        if (a < 3) {
            enemyobject[] s1 = new enemyobject[7];
            s1[0] = new enemyobject("enemy1", this.y, this.x, this.enemy1);
            s1[0].diagonal = true;
            s1[0].dx = 40;
            s1[0].dx2 = 640;
            s1[0].shoot = false;
            s1[1] = new enemyobject("enemy1", this.y + 100, this.x, this.enemy1);
            s1[1].diagonal = true;
            s1[1].dx = 40;
            s1[1].dx2 = 640;
            s1[1].shoot = false;
            s1[2] = new enemyobject("enemy1", this.y + 200, this.x, this.enemy1);
            s1[2].diagonal = true;
            s1[2].dx = 40;
            s1[2].dx2 = 640;
            s1[2].shoot = false;
            s1[3] = new enemyobject("enemy1", this.y + 300, this.x, this.enemy1);
            s1[3].diagonal = true;
            s1[3].dx = 40;
            s1[3].dx2 = 640;
            s1[3].shoot = false;
            s1[4] = new enemyobject("enemy1", this.y + 400, this.x, this.enemy1);
            s1[4].diagonal = true;
            s1[4].dx = 40;
            s1[4].dx2 = 640;
            s1[4].shoot = false;
            s1[5] = new enemyobject("enemy1", this.y + 500, this.x, this.enemy1);
            s1[5].diagonal = true;
            s1[5].dx = 40;
            s1[5].dx2 = 640;
            s1[5].shoot = false;
            s1[6] = new enemyobject("enemy1", this.y + 600, this.x, this.enemy1);
            s1[6].diagonal = true;
            s1[6].dx = 40;
            s1[6].dx2 = 640;
            s1[6].shoot = false;
            this.len = 6;
            return s1;
        }
        if (a < 6) {
            enemyobject[] s1 = new enemyobject[7];
            s1[0] = new enemyobject("enemy1", this.y, this.x + 600, this.enemy1);
            s1[0].diagonal = true;
            s1[0].dx = 40;
            s1[0].dx2 = 640;
            s1[0].shoot = false;
            s1[1] = new enemyobject("enemy1", this.y + 100, this.x + 600, this.enemy1);
            s1[1].diagonal = true;
            s1[1].dx = 40;
            s1[1].dx2 = 640;
            s1[1].shoot = false;
            s1[2] = new enemyobject("enemy1", this.y + 200, this.x + 600, this.enemy1);
            s1[2].diagonal = true;
            s1[2].dx = 40;
            s1[2].dx2 = 640;
            s1[2].shoot = false;
            s1[3] = new enemyobject("enemy1", this.y + 300, this.x + 600, this.enemy1);
            s1[3].diagonal = true;
            s1[3].dx = 40;
            s1[3].dx2 = 640;
            s1[3].shoot = false;
            s1[4] = new enemyobject("enemy1", this.y + 400, this.x + 600, this.enemy1);
            s1[4].diagonal = true;
            s1[4].dx = 40;
            s1[4].dx2 = 640;
            s1[4].shoot = false;
            s1[5] = new enemyobject("enemy1", this.y + 500, this.x + 600, this.enemy1);
            s1[5].diagonal = true;
            s1[5].dx = 40;
            s1[5].dx2 = 640;
            s1[5].shoot = false;
            s1[6] = new enemyobject("enemy1", this.y + 600, this.x + 600, this.enemy1);
            s1[6].diagonal = true;
            s1[6].dx = 40;
            s1[6].dx2 = 640;
            s1[6].shoot = false;
            this.len = 6;
            return s1;
        }
        if (a < 8) {
            enemyobject[] s1 = new enemyobject[7];
            s1[0] = new enemyobject("enemy1", this.y, this.x + 0, this.enemy1);
            s1[0].diagonal = true;
            s1[0].dx = 40;
            s1[0].dx2 = 640;
            s1[0].shoot = false;
            s1[1] = new enemyobject("enemy1", this.y + 100, this.x + 600, this.enemy1);
            s1[1].diagonal = true;
            s1[1].dx = 40;
            s1[1].dx2 = 640;
            s1[1].shoot = false;
            s1[2] = new enemyobject("enemy1", this.y + 200, this.x + 0, this.enemy1);
            s1[2].diagonal = true;
            s1[2].dx = 40;
            s1[2].dx2 = 640;
            s1[2].shoot = false;
            s1[3] = new enemyobject("enemy1", this.y + 300, this.x + 600, this.enemy1);
            s1[3].diagonal = true;
            s1[3].dx = 40;
            s1[3].dx2 = 640;
            s1[3].shoot = false;
            s1[4] = new enemyobject("enemy1", this.y + 400, this.x + 0, this.enemy1);
            s1[4].diagonal = true;
            s1[4].dx = 40;
            s1[4].dx2 = 640;
            s1[4].shoot = false;
            s1[5] = new enemyobject("enemy1", this.y + 500, this.x + 600, this.enemy1);
            s1[5].diagonal = true;
            s1[5].dx = 40;
            s1[5].dx2 = 640;
            s1[5].shoot = false;
            s1[6] = new enemyobject("enemy1", this.y + 600, this.x + 0, this.enemy1);
            s1[6].diagonal = true;
            s1[6].dx = 40;
            s1[6].dx2 = 640;
            s1[6].shoot = false;
            this.len = 6;
            return s1;
        }
        enemyobject[] s1 = new enemyobject[7];
        s1[0] = new enemyobject("enemy1", this.y, this.x + 600, this.enemy1);
        s1[0].diagonal = true;
        s1[0].dx = 40;
        s1[0].dx2 = 640;
        s1[0].shoot = false;
        s1[1] = new enemyobject("enemy1", this.y + 100, this.x + 0, this.enemy1);
        s1[1].diagonal = true;
        s1[1].dx = 40;
        s1[1].dx2 = 640;
        s1[1].shoot = false;
        s1[2] = new enemyobject("enemy1", this.y + 200, this.x + 600, this.enemy1);
        s1[2].diagonal = true;
        s1[2].dx = 40;
        s1[2].dx2 = 640;
        s1[2].shoot = false;
        s1[3] = new enemyobject("enemy1", this.y + 300, this.x + 0, this.enemy1);
        s1[3].diagonal = true;
        s1[3].dx = 40;
        s1[3].dx2 = 640;
        s1[3].shoot = false;
        s1[4] = new enemyobject("enemy1", this.y + 400, this.x + 600, this.enemy1);
        s1[4].diagonal = true;
        s1[4].dx = 40;
        s1[4].dx2 = 640;
        s1[4].shoot = false;
        s1[5] = new enemyobject("enemy1", this.y + 500, this.x + 0, this.enemy1);
        s1[5].diagonal = true;
        s1[5].dx = 40;
        s1[5].dx2 = 640;
        s1[5].shoot = false;
        s1[6] = new enemyobject("enemy1", this.y + 600, this.x + 600, this.enemy1);
        s1[6].diagonal = true;
        s1[6].dx = 40;
        s1[6].dx2 = 640;
        s1[6].shoot = false;
        this.len = 6;
        return s1;
    }
}

