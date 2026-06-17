//Author =Abhisek Singh

import java.awt.*;

class strategymaker {
    int a = 0;
    strategy0 s0;
    strategy1 s1;
    strategy2 s2;
    strategy3 s3;
    strategy4 s4;
    strategy5 s5;
    strategy6 s6;
    strategy7 s7;
    strategy8 s8;
    strategy9 s9;
    shield[] sh = new shield[10];
    bolt[] bo = new bolt[10];
    star[] st = new star[10];
    int stry = 0;
    int fil;

    public strategymaker(Image i, Image j, Image k, Image l, Image m) {
        this.s0 = new strategy0(i, j, k, l, m);
        this.s1 = new strategy1(i, j, k, l, m);
        this.s2 = new strategy2(i, j, k, l, m);
        this.s3 = new strategy3(i, j, k, l, m);
        this.s4 = new strategy4(i, j, k, l, m);
        this.s5 = new strategy5(i, j, k, l, m);
        this.s6 = new strategy6(i, j, k, l, m);
        this.s7 = new strategy7(i, j, k, l, m);
        this.s8 = new strategy8(i, j, k, l, m);
        this.s9 = new strategy9(i, j, k, l, m);
    }

    public static int returnnum() {
        return (int) (Math.random() * 10.0);
    }

    public enemyobject[][] create() {
        int i;
        this.stry = 0;
        if (this.a == 0) {
            int i2;
            int i3;
            this.a = 1;
            enemyobject[][] s2 = new enemyobject[10][30];
            this.s0.y = this.stry = -700;
            enemyobject[] s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[0][i2] = s1[i2];
            }
            this.s0.y = this.stry = -2100;
            s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[1][i2] = s1[i2];
            }
            this.s0.y = this.stry = -3500;
            s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[2][i2] = s1[i2];
            }
            this.s0.y = this.stry = -4900;
            s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[3][i2] = s1[i2];
            }
            this.s0.y = this.stry = -6300;
            s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[4][i2] = s1[i2];
            }
            this.s0.y = this.stry = -7700;
            s1 = this.s0.create();
            for (i2 = 0; i2 <= this.s0.len; ++i2) {
                s2[5][i2] = s1[i2];
            }
            int l2 = strategymaker.returnnum();
            this.stry = -9100;
            s1 = this.fill(l2);
            for (i3 = 0; i3 <= this.fil; ++i3) {
                s2[6][i3] = s1[i3];
            }
            l2 = strategymaker.returnnum();
            this.stry = -10500;
            s1 = this.fill(l2);
            for (i3 = 0; i3 <= this.fil; ++i3) {
                s2[7][i3] = s1[i3];
            }
            l2 = strategymaker.returnnum();
            this.stry = -11900;
            s1 = this.fill(l2);
            for (i3 = 0; i3 <= this.fil; ++i3) {
                s2[8][i3] = s1[i3];
            }
            l2 = strategymaker.returnnum();
            this.stry = -13300;
            s1 = this.fill(l2);
            for (i3 = 0; i3 <= this.fil; ++i3) {
                s2[9][i3] = s1[i3];
            }
            return s2;
        }
        enemyobject[][] s2 = new enemyobject[10][30];
        int l2 = strategymaker.returnnum();
        this.stry = -700;
        enemyobject[] s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[0][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -2100;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[1][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -3500;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[2][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -4900;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[3][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -6300;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[4][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -7700;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[5][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -9100;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[6][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -10500;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[7][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -11900;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[8][i] = s1[i];
        }
        l2 = strategymaker.returnnum();
        this.stry = -13300;
        s1 = this.fill(l2);
        for (i = 0; i <= this.fil; ++i) {
            s2[9][i] = s1[i];
        }
        return s2;
    }

    public enemyobject[] fill(int a) {
        if (a == 0) {
            int s;
            this.s0.y = this.stry;
            enemyobject[] k1 = this.s0.create();
            this.fil = this.s0.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s0.shieldx;
                this.sh[s].y = this.s0.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s0.boltx;
                this.bo[s].y = this.s0.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s0.starx;
                this.st[s].y = this.s0.stary;
            }
            return k1;
        }
        if (a == 1) {
            int s;
            this.s1.y = this.stry;
            enemyobject[] k1 = this.s1.create();
            this.fil = this.s1.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s1.shieldx;
                this.sh[s].y = this.s1.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s1.boltx;
                this.bo[s].y = this.s1.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s1.starx;
                this.st[s].y = this.s1.stary;
            }
            return k1;
        }
        if (a == 2) {
            int s;
            this.s2.y = this.stry;
            enemyobject[] k1 = this.s2.create();
            this.fil = this.s2.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s2.shieldx;
                this.sh[s].y = this.s2.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s2.boltx;
                this.bo[s].y = this.s2.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s2.starx;
                this.st[s].y = this.s2.stary;
            }
            return k1;
        }
        if (a == 3) {
            int s;
            this.s3.y = this.stry;
            enemyobject[] k1 = this.s3.create();
            this.fil = this.s3.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s3.shieldx;
                this.sh[s].y = this.s3.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s3.boltx;
                this.bo[s].y = this.s3.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s3.starx;
                this.st[s].y = this.s3.stary;
            }
            return k1;
        }
        if (a == 4) {
            int s;
            this.s4.y = this.stry;
            enemyobject[] k1 = this.s4.create();
            this.fil = this.s4.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s4.shieldx;
                this.sh[s].y = this.s4.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s4.boltx;
                this.bo[s].y = this.s4.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s4.starx;
                this.st[s].y = this.s4.stary;
            }
            return k1;
        }
        if (a == 5) {
            int s;
            this.s5.y = this.stry;
            enemyobject[] k1 = this.s5.create();
            this.fil = this.s5.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s5.shieldx;
                this.sh[s].y = this.s5.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s5.boltx;
                this.bo[s].y = this.s5.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s5.starx;
                this.st[s].y = this.s5.stary;
            }
            return k1;
        }
        if (a == 6) {
            int s;
            this.s6.y = this.stry;
            enemyobject[] k1 = this.s6.create();
            this.fil = this.s6.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s6.shieldx;
                this.sh[s].y = this.s6.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s6.boltx;
                this.bo[s].y = this.s6.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s6.starx;
                this.st[s].y = this.s6.stary;
            }
            return k1;
        }
        if (a == 7) {
            int s;
            this.s7.y = this.stry;
            enemyobject[] k1 = this.s7.create();
            this.fil = this.s7.len;
            int k = (int) (Math.random() * 100.0);
            if (k > 85 && k < 91) {
                s = this.powerup("shield");
                this.sh[s] = new shield();
                this.sh[s].x = this.s7.shieldx;
                this.sh[s].y = this.s7.shieldy;
            }
            if ((k = (int) (Math.random() * 100.0)) > 65 && k < 76) {
                s = this.powerup("bolt");
                this.bo[s] = new bolt();
                this.bo[s].x = this.s7.boltx;
                this.bo[s].y = this.s7.bolty;
            }
            if ((k = (int) (Math.random() * 100.0)) > 95 && k < 99) {
                s = this.powerup("star");
                this.st[s] = new star();
                this.st[s].x = this.s7.starx;
                this.st[s].y = this.s7.stary;
            }
            return k1;
        }
        if (a == 8) {
            this.s8.y = this.stry;
            enemyobject[] k1 = this.s8.create();
            this.fil = this.s8.len;
            return k1;
        }
        if (a == 9) {
            this.s9.y = this.stry;
            enemyobject[] k1 = this.s9.create();
            this.fil = this.s9.len;
            return k1;
        }
        return null;
    }

    public int powerup(String a) {
        int k;
        block3:
        {
            block5:
            {
                block4:
                {
                    k = 0;
                    if (a != "shield") break block4;
                    for (int i = 0; i <= 9; ++i) {
                        if (this.sh[i] != null) continue;
                        k = i;
                        break block3;
                    }
                    break block3;
                }
                if (a != "bolt") break block5;
                for (int i = 0; i <= 9; ++i) {
                    if (this.bo[i] != null) continue;
                    k = i;
                    break block3;
                }
                break block3;
            }
            if (a != "star") break block3;
            for (int i = 0; i <= 9; ++i) {
                if (this.st[i] != null) continue;
                k = i;
                break;
            }
        }
        return k;
    }
}

