//Author =Abhisek Singh

import java.awt.*;

class enemyobject {
    String identity;
    boolean shoot;
    enemyshots[] fire;
    int x;
    int y;
    boolean follow;
    boolean diagonal = false;
    boolean diagonalr;
    boolean diagonall;
    int crashx;
    int crashy;
    Image image;
    int hp;
    int dx;
    int dx2;
    int shoottime;
    int shootk = 0;

    public enemyobject(String identity, int y, int x, Image im) {
        this.x = x;
        this.y = y;
        this.identity = identity;
        this.image = im;
        if (identity == "asteroid") {
            this.shoot = false;
            this.crashx = 100;
            this.crashy = 100;
            this.follow = false;
            this.hp = 1000;
        } else if (identity == "enemy1" || identity == "enemy2" || identity == "enemy3" || identity == "enemy4") {
            this.shoot = true;
            this.fire = new enemyshots[2];
            this.crashx = 100;
            this.crashy = 85;
            this.follow = false;
            this.hp = 150;
        }
    }

    public void move() {
        this.y += 5;
        if (this.y >= 0) {
            if (this.x == this.dx && this.diagonal) {
                this.diagonalr = true;
                this.diagonall = false;
            } else if (this.x == this.dx2 && this.diagonal) {
                this.diagonalr = false;
                this.diagonall = true;
            }
            if (this.diagonalr) {
                this.x += 5;
            }
            if (this.diagonall) {
                this.x -= 5;
            }
        }
    }

    public void shoot() {
        if (this.shoottime == 0 && this.y >= 0) {
            int k = 0;
            for (int i = 0; i <= 1; ++i) {
                if (this.fire[i] != null) continue;
                k = i;
                break;
            }
            this.shoottime = 20;
            if (k == 0) {
                this.fire[k] = new enemyshots(this.x + 20, this.y + 85);
                k = 1;
            } else if (k == 1) {
                this.fire[k] = new enemyshots(this.x + 70, this.y + 85);
                k = 0;
            }
        } else if (this.shoottime > 0) {
            --this.shoottime;
        }
    }

    public boolean shootcheck(int x, int y) {
        if (this.x < x && this.x + this.crashx > x + 10 && this.y + this.crashy >= y && this.y <= y + 40) {
            return true;
        }
        return false;
    }

    public boolean collisioncheck(int x, int y) {
        if (this.x + 5 < x + 30 && this.x + this.crashx - 5 > x + 60 && y <= this.y + this.crashy - 5 && y + 75 >= this.y + 5 || this.x + 5 <= x + 30 && this.x + this.crashx - 5 >= x && y + 30 <= this.y + this.crashy - 5 && y + 75 >= this.y + 5 || this.x + 5 <= x + 100 && this.x + this.crashx - 5 >= x + 60 && y + 30 <= this.y + this.crashy - 5 && y + 75 >= this.y + 5) {
            return true;
        }
        return false;
    }
}

