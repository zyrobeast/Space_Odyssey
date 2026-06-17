//Author =Abhisek Singh
class boss {
    int x = 0;
    int y = -14700;
    boolean shield;
    boolean ws;
    boolean moveattack;
    boolean ma;
    boolean right;
    boolean left;
    int hp;
    int wsdelay = 50;
    bossshots[] fire = new bossshots[2];

    public boss() {
        int a = (int) (Math.random() * 10.0);
        if (a < 2) {
            this.shield = false;
            this.hp = 6000;
        } else if (a < 4) {
            this.shield = true;
            this.hp = 8000;
        } else if (a < 6) {
            this.shield = false;
            this.ws = true;
            this.hp = 6000;
        } else if (a < 8) {
            this.shield = true;
            this.hp = 8000;
            this.ws = true;
        } else if (a < 10) {
            this.moveattack = true;
            this.hp = 6000;
        }
        a = (int) (Math.random() * 100.0);
        this.x = a < 50 ? 0 : 630;
    }

    public void move() {
        if (this.shield && this.hp <= 6000) {
            this.shield = false;
        }
        if (this.y < 0) {
            this.y += 5;
        }
        if (this.y >= 0) {
            if (this.x == 0) {
                this.right = true;
                this.left = false;
            } else if (this.x + 150 == 780) {
                this.right = false;
                this.left = true;
            }
            if (this.right) {
                this.x += 5;
            }
            if (this.left) {
                this.x -= 5;
            }
            if (this.ma && this.right) {
                this.x -= 5;
            } else if (this.ma && this.left) {
                this.x += 5;
            }
            if (this.moveattack && this.right && !this.ma && this.y > 0) {
                this.x -= 5;
            } else if (this.moveattack && this.left && !this.ma && this.y > 0) {
                this.x += 5;
            }
            if (this.ma && this.y + 100 < 780) {
                this.y += 20;
            } else if (this.ma && this.y + 100 == 780) {
                this.ma = false;
            }
            if (this.moveattack && this.y > 0) {
                this.y -= 5;
            }
        }
    }

    public void shoot(int x) {
        if (this.y >= 0) {
            if (!this.ws && !this.moveattack) {
                if (this.x < x + 20 && this.x + 150 > x + 80 && this.fire[0] == null && this.fire[1] == null) {
                    this.fire[0] = new bossshots(this.x + 25, this.y + 100);
                    this.fire[1] = new bossshots(this.x + 115, this.y + 100);
                }
            } else if (this.ws) {
                if (this.wsdelay == 0) {
                    if (this.fire[0] == null && this.fire[1] == null) {
                        this.fire[0] = new bossshots(this.x + 25, this.y + 100);
                        this.fire[1] = new bossshots(this.x + 115, this.y + 100);
                    }
                    this.wsdelay = 30;
                } else if (this.wsdelay > 0 && this.fire[0] == null && this.fire[1] == null) {
                    --this.wsdelay;
                }
            } else if (this.x < x + 20 && this.x + 150 > x + 80 && this.moveattack && this.y == 0) {
                this.ma = true;
            }
        }
    }

    public boolean shootcheck(int x, int y) {
        if (this.x < x + 10 && this.x + 150 > x && this.y + 100 >= y && this.y <= y + 75) {
            return true;
        }
        return false;
    }

    public boolean collisioncheck(int x, int y) {
        if (this.x + 10 < x + 100 && this.x + 150 - 10 > x && this.y + 100 >= y && this.y <= y + 75) {
            return true;
        }
        return false;
    }
}

