//Author =Abhisek Singh

import javax.swing.*;
import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.URL;

public class Game
        extends Canvas
        implements Runnable,
        MouseListener,
        KeyListener,
        MouseMotionListener {
    Thread th;
    Thread pmh;
    Thread bmh;
    Thread bmsh;
    Thread aa;
    Thread bb;
    Thread cc;
    Thread dd;
    bm bm;
    bm bms;
    int cx;
    Robot robot;
    DisplayMode[] POSSIBLE_MODES = new DisplayMode[]{new DisplayMode(1024, 768, 32, 0), new DisplayMode(1024, 768, 24, 0), new DisplayMode(1024, 768, 16, 0)};
    playershots[] Shots = new playershots[10];
    playershots[] Shots2 = new playershots[10];
    playerdestroyed[] pd = new playerdestroyed[10];
    Thread ra;
    int load;
    int y;
    int health = 1;
    Image enemyfire;
    Image bshield;
    Image background;
    Image shot;
    Image healthpic;
    Image fire;
    Image menubutton1;
    Image topbanner;
    Image menubutton2;
    Image menubutton3;
    Image textfield;
    Image enemy1;
    Image enemy2;
    Image enemy3;
    Image enemy4;
    Image boss;
    Image sh;
    Image bo;
    Image st;
    Image shi;
    boolean newgamepressed;
    boolean highscorepressed;
    boolean instructionpressed;
    boolean creditspressed;
    boolean highscoreexitpressed;
    boolean creditsexitpressed;
    boolean instructionexitpressed;
    boolean gameexitpressed;
    boolean gameexityes;
    boolean gameexitno;
    boolean gameexityespressed;
    boolean gameexitnopressed;
    boolean nameenterexitpressed;
    boolean gameonexitpressed;
    boolean gameonexityespressed;
    boolean gameonexitnopressed;
    boolean gameonexit;
    boolean gameover;
    Image asteroid;
    Image enemyjet;
    boolean loaded = false;
    boolean click = false;
    JFrame frame;
    Image i2;
    Graphics db;
    player p;
    player pm;
    int score;
    int playerhighscore;
    gm laserfire;
    gm buttonpressed;
    gm destroy;
    gm powerup;
    String playerhighscorename;
    String playername = "";
    key right;
    key up;
    key left;
    key down;
    key space;
    Font f = new Font("Lucida Handwriting", 1, 20);
    boolean menu;
    boolean gameon;
    boolean instruction;
    boolean credits;
    boolean highscore;
    boolean gameexit;
    boolean pmright;
    boolean pmleft;
    boolean nameentered;
    Cursor hand;
    Cursor ship;
    strategymaker strategymaker;
    destroyed[] ds = new destroyed[100];
    enemyobject[][] enemy = new enemyobject[10][30];
    shield[] shield = new shield[10];
    bolt[] bolt = new bolt[10];
    star[] star = new star[10];
    boss bos;
    double check;
    boolean scorechanged;

    public static void main(String[] args) {
        if (!new File(System.getProperty("user.dir") + "\\Space Odyssey.exe").exists())
            System.exit(0);
        for (int i = 0; i <= 50; ++i) {
            for (int j = 0; j <= 99999999; ++j) {
            }
        }
        new Game().start();
    }

    public void start() {
        this.hand = new Cursor(12);
        File jh = new File("C://sogamein.spaceodyssey");
        if (!jh.exists()) {
            System.exit(0);
        }

        try {
            FileReader file = new FileReader("images/gameinfo.spaceodyssey");
            BufferedReader b = new BufferedReader(file);
            this.check = Double.parseDouble(b.readLine());
            this.playerhighscorename = b.readLine();
            this.playerhighscore = Integer.parseInt(b.readLine());
            b.close();
        } catch (Exception e) {
            // empty catch block
        }
        double check2 = 0.0;
        try {
            FileReader file = new FileReader("C://sogamein.spaceodyssey");
            BufferedReader b = new BufferedReader(file);
            check2 = Double.parseDouble(b.readLine());
            b.close();
        } catch (Exception e) {
            // empty catch block
        }
        if (check2 != this.check) {
            System.exit(0);
        }
        this.frame = new JFrame("SPACE ODYSSEY");
        this.frame.setBackground(Color.black);
        this.setFont(this.f);
        this.bm = new bm(0);
        this.bms = new bm(10);
        this.frame.add(this);
        this.frame.setLocationRelativeTo(null);
        this.frame.setDefaultCloseOperation(3);
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Image cursor = imagedecoder.getImage("images//cursor//cursor.ima", 30, 33);
        this.ship = toolkit.createCustomCursor(cursor, new Point(this.getX(), this.getY()), "");
        this.frame.setCursor(this.ship);
        this.frame.setUndecorated(true);
        this.frame.requestFocus();
        this.frame.setIconImage(imagedecoder.getImage("images//player.ima", 256, 256));
        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice device = env.getDefaultScreenDevice();
        DisplayMode d = device.getDisplayMode();
        if (d.getWidth() < 1024) {
            System.exit(0);
        }
        if (d.getHeight() < 768) {
            System.exit(0);
        }
        device.setFullScreenWindow(this.frame);
        if (device.isDisplayChangeSupported()) {
            DisplayMode dk = displaycheck.findFirstCompatibleMode(this.POSSIBLE_MODES);
            try {
                device.setDisplayMode(dk);
            } catch (Exception e) {
                // empty catch block
            }
            this.cx = 0;
            this.frame.setSize(dk.getWidth(), dk.getHeight());
        } else {
            this.cx = (d.getWidth() - 1024) / 2;
            this.frame.setSize(d.getWidth(), d.getHeight());
        }
        this.frame.setResizable(false);
        this.frame.setVisible(true);
        this.laserfire = new gm();
        this.buttonpressed = new gm();
        this.powerup = new gm();
        this.destroy = new gm();
        this.loaded = false;
        this.loadmisc();
        this.loadpic();
        this.loaded = true;
        this.pm = new player(imagedecoder.getImage("images//images//player.ima", 112, 75));
        this.p = new player(imagedecoder.getImage("images//images//player.ima", 112, 75));
        this.menu = true;
        this.pm.x = 0;
        this.pm.y = 670;
        this.left = new key(37);
        this.up = new key(38);
        this.down = new key(40);
        this.space = new key(32);
        this.right = new key(39);
        this.addKeyListener(this);
        this.setFocusable(true);
        this.addMouseListener(this);
        this.setFocusable(true);
        this.addMouseMotionListener(this);
        this.setFocusable(true);
        this.addKeyListener(this.space);
        this.setFocusable(true);
        this.addKeyListener(this.right);
        this.setFocusable(true);
        this.addKeyListener(this.left);
        this.setFocusable(true);
        this.addKeyListener(this.up);
        this.setFocusable(true);
        this.addKeyListener(this.down);
        this.setFocusable(true);
        this.bmh = new Thread(this.bm);
        this.th = new Thread(this);
        this.ra = new Thread(this.p);
        this.pmh = new Thread(this.pm);
        this.bmsh = new Thread(this.bms);
        this.aa = new Thread(this.destroy);
        this.bb = new Thread(this.laserfire);
        this.cc = new Thread(this.buttonpressed);
        this.dd = new Thread(this.powerup);
        try {
            this.robot = new Robot();
        } catch (Exception e) {
            // empty catch block
        }
        this.th.setPriority(10);
        this.th.start();
        this.pmh.start();
        this.ra.start();
        this.bmh.start();
        this.bmsh.start();
        this.aa.start();
        this.bb.start();
        this.cc.start();
        this.dd.start();
    }

    public void loadmisc() {
        int i;
        this.load = 1;
        URL url = Game.class.getResource("Sound/laser.wav");
        this.laserfire.clip = Applet.newAudioClip(url);
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.load = 2;
        url = Game.class.getResource("Sound/click.wav");
        this.buttonpressed.clip = Applet.newAudioClip(url);
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.load = 3;
        url = Game.class.getResource("Sound/explosion.wav");
        this.destroy.clip = Applet.newAudioClip(url);
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.load = 4;
        url = Game.class.getResource("Sound/powerup.wav");
        this.powerup.clip = Applet.newAudioClip(url);
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.load = 5;
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
    }

    public void loadpic() {
        int i;
        this.load = 6;
        this.background = imagedecoder.getImage("images//Backgrounds//purple.ima", 780, 700);
        this.shot = imagedecoder.getImage("images//images//Effects//playerbeam.ima", 9, 54);
        this.healthpic = imagedecoder.getImage("images//images//player_life.ima", 37, 26);
        this.fire = imagedecoder.getImage("images//images//Effects//playerfire.ima", 14, 31);
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.topbanner = imagedecoder.getImage("images//MenuScreen//top_banner.ima", 640, 50);
        this.asteroid = imagedecoder.getImage("images//Aestroids//aestroid_brown.ima", 512, 512);
        destroyed.d1 = imagedecoder.getImage("images//enemyexplosion//1_0.ima", 256, 256);
        destroyed.d2 = imagedecoder.getImage("images//enemyexplosion//1_1.ima", 256, 256);
        destroyed.d3 = imagedecoder.getImage("images//enemyexplosion//1_2.ima", 256, 256);
        destroyed.d4 = imagedecoder.getImage("images//enemyexplosion//1_3.ima", 256, 256);
        destroyed.d5 = imagedecoder.getImage("images//enemyexplosion//1_4.ima", 256, 256);
        destroyed.d6 = imagedecoder.getImage("images//enemyexplosion//1_5.ima", 256, 256);
        destroyed.d7 = imagedecoder.getImage("images//enemyexplosion//1_6.ima", 256, 256);
        destroyed.d8 = imagedecoder.getImage("images//enemyexplosion//1_7.ima", 256, 256);
        destroyed.d9 = imagedecoder.getImage("images//enemyexplosion//1_8.ima", 256, 256);
        destroyed.d10 = imagedecoder.getImage("images//enemyexplosion//1_9.ima", 256, 256);
        destroyed.d11 = imagedecoder.getImage("images//enemyexplosion//1_10.ima", 256, 256);
        destroyed.d12 = imagedecoder.getImage("images//enemyexplosion//1_11.ima", 256, 256);
        destroyed.d13 = imagedecoder.getImage("images//enemyexplosion//1_12.ima", 256, 256);
        destroyed.d14 = imagedecoder.getImage("images//enemyexplosion//1_13.ima", 256, 256);
        destroyed.d15 = imagedecoder.getImage("images//enemyexplosion//1_14.ima", 256, 256);
        destroyed.d16 = imagedecoder.getImage("images//enemyexplosion//1_15.ima", 256, 256);
        destroyed.d17 = imagedecoder.getImage("images//enemyexplosion//1_16.ima", 256, 256);
        this.load = 7;
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.menubutton1 = imagedecoder.getImage("images//MenuScreen//PNG//blue_button00.ima", 190, 49);
        this.menubutton2 = imagedecoder.getImage("images//MenuScreen//PNG//blue_button01.ima", 190, 45);
        this.textfield = imagedecoder.getImage("images//images//textfield.ima", 300, 50);
        this.st = imagedecoder.getImage("images//images//Power-ups//star_gold.ima", 31, 30);
        this.bo = imagedecoder.getImage("images//images//Power-ups//bolt_gold.ima", 19, 30);
        this.sh = imagedecoder.getImage("images//images//Power-ups//shield_gold.ima", 30, 30);
        this.load = 8;
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.boss = imagedecoder.getImage("images//images//Enemies//boss.ima", 104, 84);
        this.enemy1 = imagedecoder.getImage("images//images//Enemies//enemy1.ima", 93, 84);
        this.enemy2 = imagedecoder.getImage("images//images//Enemies//enemy2.ima", 103, 84);
        this.enemy3 = imagedecoder.getImage("images//images//Enemies//enemy3.ima", 82, 84);
        this.enemy4 = imagedecoder.getImage("images//images//Enemies//enemy4.ima", 97, 84);
        this.load = 9;
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        this.enemyfire = imagedecoder.getImage("images//images//Effects//enemybeam.ima", 13, 37);
        this.enemyjet = imagedecoder.getImage("images//images//Effects//enemyfire.ima", 14, 31);
        this.shi = imagedecoder.getImage("images//images//Effects//shield.ima", 144, 137);
        this.bshield = imagedecoder.getImage("images//images//Effects//bshield.ima", 556, 556);
        playerdestroyed.d1 = imagedecoder.getImage("images//playerexplosion//1_0.ima", 256, 256);
        playerdestroyed.d2 = imagedecoder.getImage("images//playerexplosion//1_1.ima", 256, 256);
        playerdestroyed.d3 = imagedecoder.getImage("images//playerexplosion//1_2.ima", 256, 256);
        playerdestroyed.d4 = imagedecoder.getImage("images//playerexplosion//1_3.ima", 256, 256);
        playerdestroyed.d5 = imagedecoder.getImage("images//playerexplosion//1_4.ima", 256, 256);
        playerdestroyed.d6 = imagedecoder.getImage("images//playerexplosion//1_5.ima", 256, 256);
        this.load = 10;
        for (i = 0; i <= 999999999; ++i) {
        }
        this.repaint();
        playerdestroyed.d7 = imagedecoder.getImage("images//playerexplosion//1_6.ima", 256, 256);
        playerdestroyed.d8 = imagedecoder.getImage("images//playerexplosion//1_7.ima", 256, 256);
        playerdestroyed.d9 = imagedecoder.getImage("images//playerexplosion//1_8.ima", 256, 256);
        playerdestroyed.d10 = imagedecoder.getImage("images//playerexplosion//1_9.ima", 256, 256);
        playerdestroyed.d11 = imagedecoder.getImage("images//playerexplosion//1_10.ima", 256, 256);
        playerdestroyed.d12 = imagedecoder.getImage("images//playerexplosion//1_11.ima", 256, 256);
        playerdestroyed.d13 = imagedecoder.getImage("images//playerexplosion//1_12.ima", 256, 256);
        playerdestroyed.d14 = imagedecoder.getImage("images//playerexplosion//1_13.ima", 256, 256);
        playerdestroyed.d15 = imagedecoder.getImage("images//playerexplosion//1_14.ima", 256, 256);
        playerdestroyed.d16 = imagedecoder.getImage("images//playerexplosion//1_15.ima", 256, 256);
        playerdestroyed.d17 = imagedecoder.getImage("images//playerexplosion//1_16.ima", 256, 256);
        if (this.background == null || this.shot == null || this.healthpic == null || this.fire == null || this.topbanner == null || this.asteroid == null || destroyed.d1 == null || destroyed.d2 == null || destroyed.d3 == null || destroyed.d4 == null || destroyed.d5 == null || destroyed.d6 == null || destroyed.d7 == null || destroyed.d8 == null || destroyed.d9 == null || destroyed.d10 == null || destroyed.d11 == null || destroyed.d12 == null || destroyed.d13 == null || destroyed.d14 == null || destroyed.d15 == null || destroyed.d16 == null || destroyed.d17 == null || this.menubutton1 == null || this.menubutton2 == null || this.textfield == null || this.st == null || this.bo == null || this.sh == null || this.boss == null || this.enemy1 == null || this.enemy2 == null || this.enemy3 == null || this.enemy4 == null || this.enemyfire == null || this.enemyjet == null || this.shi == null || this.bshield == null || playerdestroyed.d1 == null || playerdestroyed.d2 == null || playerdestroyed.d3 == null || playerdestroyed.d4 == null || playerdestroyed.d5 == null || playerdestroyed.d6 == null || playerdestroyed.d7 == null || playerdestroyed.d8 == null || playerdestroyed.d9 == null || playerdestroyed.d10 == null || playerdestroyed.d11 == null || playerdestroyed.d12 == null || playerdestroyed.d13 == null || playerdestroyed.d14 == null || playerdestroyed.d15 == null || playerdestroyed.d16 == null || playerdestroyed.d17 == null) {
            System.exit(0);
        }
        this.strategymaker = new strategymaker(this.asteroid, this.enemy1, this.enemy2, this.enemy3, this.enemy4);
    }

    @Override
    public void run() {
        do {
            int i;
            if (this.menu) {
                if (this.pm.x == 0) {
                    this.pmright = true;
                    this.pmleft = false;
                } else if (this.pm.x + 110 == 1000) {
                    this.pmright = false;
                    this.pmleft = true;
                }
                if (this.pmright) {
                    this.pm.x += 5;
                } else if (this.pmleft) {
                    this.pm.x -= 5;
                }
                for (i = 0; i <= 9; ++i) {
                    if (this.Shots2[i] != null) continue;
                    this.Shots2[i] = this.pm.createshot();
                    break;
                }
                for (i = 0; i <= 9; ++i) {
                    if (this.Shots2[i] == null) continue;
                    this.Shots2[i].move();
                }
                for (i = 0; i <= 9; ++i) {
                    if (this.Shots2[i] == null || this.Shots2[i].y != 50) continue;
                    this.Shots2[i] = null;
                }
                try {
                    Thread.sleep(14L);
                } catch (Exception e) {
                    // empty catch block
                }
                this.repaint();
                continue;
            }
            if (this.gameon) {
                if (this.nameentered) {
                    int k;
                    int j;
                    int j2;
                    if (this.space.pressed && this.click && !this.gameonexit && !this.gameover) {
                        for (int i2 = 0; i2 <= 9; ++i2) {
                            if (this.Shots[i2] != null) continue;
                            this.Shots[i2] = this.p.createshot();
                            if (this.Shots[i2] == null) break;
                            this.laserfire.play();
                            break;
                        }
                    }
                    if (this.right.pressed && this.p.x + 110 < 780 && !this.gameonexit && !this.gameover) {
                        this.p.x += 5;
                    }
                    if (this.left.pressed && this.p.x > 0 && !this.gameonexit && !this.gameover) {
                        this.p.x -= 5;
                    }
                    if (this.up.pressed && this.p.y > 0 && !this.gameonexit && !this.gameover) {
                        this.p.y -= 5;
                    }
                    if (this.down.pressed && this.p.y + 75 < 700 && !this.gameonexit && !this.gameover) {
                        this.p.y += 5;
                    }
                    if (this.bos == null) {
                        this.enemy = this.strategymaker.create();
                        this.shield = this.strategymaker.sh;
                        this.bolt = this.strategymaker.bo;
                        this.star = this.strategymaker.st;
                        this.bos = new boss();
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.gameonexit || this.gameover)
                                continue;
                            this.enemy[i][j].move();
                        }
                    }
                    for (j2 = 0; j2 <= 9; ++j2) {
                        if (this.gameonexit || this.shield[j2] == null || this.gameonexit || this.gameover) continue;
                        this.shield[j2].move();
                    }
                    for (j2 = 0; j2 <= 9; ++j2) {
                        if (this.gameonexit || this.bolt[j2] == null || this.gameonexit || this.gameover) continue;
                        this.bolt[j2].move();
                    }
                    for (j2 = 0; j2 <= 9; ++j2) {
                        if (this.gameonexit || this.star[j2] == null || this.gameonexit || this.gameover) continue;
                        this.star[j2].move();
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.gameonexit || this.gameover || this.enemy[i][j].identity == "asteroid" || !this.enemy[i][j].shoot || this.gameonexit || this.gameover)
                                continue;
                            this.enemy[i][j].shoot();
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.enemy[i][j].identity == "asteroid" || !this.enemy[i][j].shoot || this.gameonexit || this.gameover)
                                continue;
                            for (k = 0; k <= 1; ++k) {
                                if (this.enemy[i][j].fire[k] == null || this.gameonexit || this.gameover) continue;
                                this.enemy[i][j].fire[k].move();
                            }
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.enemy[i][j].identity == "asteroid" || !this.enemy[i][j].shoot || this.gameonexit || this.gameover)
                                continue;
                            for (k = 0; k <= 1; ++k) {
                                if (this.enemy[i][j].fire[k] == null || this.gameonexit || this.gameover || this.enemy[i][j].fire[k].y < 700)
                                    continue;
                                this.enemy[i][j].fire[k] = null;
                            }
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || !this.enemy[i][j].collisioncheck(this.p.x, this.p.y))
                                continue;
                            this.destroy.play();
                            this.ds[this.nextd()] = new destroyed(this.enemy[i][j].x - 60 - 6 - 10, this.enemy[i][j].y - 30 - 6 - 10 - 5 - 5 - 5);
                            if (!shieldactive.active) {
                                this.p.hp -= 100;
                            } else if (shieldactive.active) {
                                this.score = this.enemy[i][j].identity.equals("asteroid") ? (this.score += 100) : (this.score += 10);
                            }
                            this.enemy[i][j] = null;
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.enemy[i][j].x < 700) continue;
                            this.enemy[i][j] = null;
                        }
                    }
                    for (i = 0; i <= 99; ++i) {
                        if (this.ds[i] == null || this.ds[i].time > 0 || this.gameonexit) continue;
                        this.ds[i] = null;
                    }
                    for (i = 0; i <= 99; ++i) {
                        if (this.ds[i] == null || this.ds[i].time <= 0 || this.gameonexit) continue;
                        --this.ds[i].time;
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.enemy[i][j] == null) continue;
                            for (k = 0; k <= 9; ++k) {
                                if (this.Shots[k] == null || !this.enemy[i][j].shootcheck(this.Shots[k].x, this.Shots[k].y))
                                    continue;
                                if (!boltactive.active) {
                                    this.Shots[k] = null;
                                }
                                this.enemy[i][j].hp -= this.p.damage;
                            }
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.enemy[i][j].hp > 0) continue;
                            this.score = this.enemy[i][j].identity.equals("asteroid") ? (this.score += 100) : (this.score += 10);
                            this.destroy.play();
                            this.ds[this.nextd()] = new destroyed(this.enemy[i][j].x - 60 - 6 - 10, this.enemy[i][j].y - 30 - 6 - 10 - 5 - 5 - 5);
                            this.enemy[i][j] = null;
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.gameonexit || this.enemy[i][j] == null || this.enemy[i][j].identity == "asteroid" || !this.enemy[i][j].shoot || this.gameonexit || this.gameover)
                                continue;
                            for (k = 0; k <= 1; ++k) {
                                if (this.enemy[i][j].fire[k] == null || this.gameonexit || this.gameover || this.enemy[i][j].fire[k].x < this.p.x || this.enemy[i][j].fire[k].x + 10 > this.p.x + 75 || this.enemy[i][j].fire[k].y > this.p.y + 75 || this.enemy[i][j].fire[k].y + 35 < this.p.y)
                                    continue;
                                if (!shieldactive.active) {
                                    this.p.hp -= 50;
                                }
                                this.enemy[i][j].fire[k] = null;
                            }
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.enemy[i][j] == null || !this.enemy[i][j].shoot) continue;
                            block48:
                            for (k = 0; k <= 9; ++k) {
                                if (this.Shots[k] == null) continue;
                                for (int m = 0; m <= 1; ++m) {
                                    if (this.enemy[i][j].fire[m] == null || this.enemy[i][j].fire[m].x > this.Shots[k].x + 10 || this.enemy[i][j].fire[m].x + 10 < this.Shots[k].x || this.enemy[i][j].fire[m].y > this.Shots[k].y + 40 || this.enemy[i][j].fire[m].y + 35 < this.Shots[k].y)
                                        continue;
                                    if (!boltactive.active) {
                                        this.Shots[k] = null;
                                    }
                                    this.enemy[i][j].fire[m] = null;
                                    continue block48;
                                }
                            }
                        }
                    }
                    if (this.p != null && !this.gameonexit && !this.gameover) {
                        this.p.healthrestore();
                    }
                    if (this.bos != null && !this.gameonexit && !this.gameover) {
                        this.bos.move();
                    }
                    if (this.bos != null && !this.gameonexit && !this.gameover) {
                        this.bos.shoot(this.p.x);
                    }
                    if (this.bos != null && !this.gameonexit && !this.gameover) {
                        for (i = 0; i <= 1; ++i) {
                            if (this.bos.fire[i] == null) continue;
                            this.bos.fire[i].move();
                        }
                    }
                    if (this.bos != null && !this.gameonexit && !this.gameover) {
                        for (i = 0; i <= 1; ++i) {
                            if (this.bos.fire[i] == null || this.bos.fire[i].y < 700) continue;
                            this.bos.fire[i] = null;
                        }
                    }
                    if (this.bos != null && this.bos.collisioncheck(this.p.x, this.p.y)) {
                        this.p.hp -= 100;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.Shots[i] == null || this.bos == null || !this.bos.shootcheck(this.Shots[i].x, this.Shots[i].y))
                            continue;
                        this.bos.hp -= this.p.damage;
                        if (boltactive.active) continue;
                        this.Shots[i] = null;
                    }
                    if (this.bos != null && this.bos.hp <= 0) {
                        this.score += 1000;
                        if (this.bos.moveattack) {
                            this.score += 1000;
                        }
                        this.destroy.play();
                        this.ds[this.nextd()] = new destroyed(this.bos.x - 60 - 6 - 10, this.bos.y - 30 - 6 - 10 - 5 - 5 - 5);
                        if (this.health < 3) {
                            ++this.health;
                        }
                        this.bos = null;
                    }
                    if (this.bos != null) {
                        for (i = 0; i <= 1; ++i) {
                            if (this.bos.fire[i] == null || this.gameonexit || this.gameover || this.bos.fire[i].x + 10 < this.p.x || this.bos.fire[i].x > this.p.x + 100 || this.bos.fire[i].y > this.p.y + 75 || this.bos.fire[i].y + 35 < this.p.y)
                                continue;
                            this.p.hp = !shieldactive.active ? (this.p.hp -= 100) : (this.p.hp -= 20);
                            this.bos.fire[i] = null;
                        }
                    }
                    if (this.p.hp <= 0) {
                        for (i = 0; i <= 9; ++i) {
                            if (this.pd[i] != null) continue;
                            if (this.health <= 0) break;
                            this.destroy.play();
                            this.pd[i] = new playerdestroyed(this.p.x - 60 - 6 - 10, this.p.y - 30 - 6 - 10 - 5 - 5 - 5);
                            break;
                        }
                        if (this.health > 0) {
                            --this.health;
                        } else {
                            this.p.x = -200;
                            this.p.y = -200;
                            this.p.hp = -200;
                        }
                        if (this.health > 0) {
                            this.p.ini();
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.pd[i] == null || this.pd[i].time <= 0 || this.gameonexit) continue;
                        --this.pd[i].time;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.pd[i] == null || this.pd[i].time != 0 || this.gameonexit) continue;
                        this.pd[i] = null;
                    }
                    if (this.p.sc()) {
                        this.p.hp = 500;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.gameonexit || this.Shots[i] == null) continue;
                        this.Shots[i].move();
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.Shots[i] == null || this.Shots[i].y > 0) continue;
                        this.Shots[i] = null;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.shield[i] == null || this.shield[i].x > this.p.x + 100 || this.shield[i].x + 30 < this.p.x || this.shield[i].y + 30 < this.p.y || this.shield[i].y > this.p.y + 75)
                            continue;
                        this.powerup.play();
                        this.shield[i] = null;
                        shieldactive.active = true;
                        shieldactive.count = 800;
                    }
                    if (shieldactive.count > 0 && !this.gameonexit) {
                        --shieldactive.count;
                    }
                    if (shieldactive.active && shieldactive.count <= 0) {
                        shieldactive.active = false;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.bolt[i] == null || this.bolt[i].x > this.p.x + 100 || this.bolt[i].x + 30 < this.p.x || this.bolt[i].y + 30 < this.p.y || this.bolt[i].y > this.p.y + 75)
                            continue;
                        this.powerup.play();
                        this.bolt[i] = null;
                        boltactive.active = true;
                        boltactive.count = 800;
                    }
                    if (boltactive.count > 0 && !this.gameonexit) {
                        --boltactive.count;
                    }
                    if (boltactive.active && boltactive.count <= 0) {
                        boltactive.active = false;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.star[i] == null || this.star[i].x > this.p.x + 100 || this.star[i].x + 30 < this.p.x || this.star[i].y + 30 < this.p.y || this.star[i].y > this.p.y + 75)
                            continue;
                        this.powerup.play();
                        this.star[i] = null;
                        staractive.active = true;
                        staractive.count = 800;
                    }
                    if (staractive.count > 0 && !this.gameonexit) {
                        staractive.count -= 16;
                    }
                    if (staractive.active && staractive.count <= 0) {
                        staractive.active = false;
                    }
                    for (i = 0; i <= 9; ++i) {
                        for (j = 0; j <= 29; ++j) {
                            if (this.enemy[i][j] == null || this.enemy[i][j].y <= 0 || !staractive.active) continue;
                            this.score = this.enemy[i][j].equals("asteroid") ? (this.score += 100) : (this.score += 10);
                            this.destroy.play();
                            this.ds[this.nextd()] = new destroyed(this.enemy[i][j].x - 60 - 6 - 10, this.enemy[i][j].y - 30 - 6 - 10 - 5 - 5 - 5);
                            this.enemy[i][j] = null;
                        }
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.shield[i] == null || this.shield[i].y < 700) continue;
                        this.shield[i] = null;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.bolt[i] == null || this.bolt[i].y < 700) continue;
                        this.bolt[i] = null;
                    }
                    for (i = 0; i <= 9; ++i) {
                        if (this.star[i] == null || this.star[i].y < 700) continue;
                        this.star[i] = null;
                    }
                    if (this.health == 0) {
                        this.gameover = true;
                    }
                    if (this.gameover && this.score >= this.playerhighscore && !this.scorechanged) {
                        File fold = new File("images/gameinfo.spaceodyssey");
                        fold.delete();
                        File fnew = new File("images/gameinfo.spaceodyssey");
                        String a = "" + this.check + "\r\n" + this.playername + "\r\n" + this.score;
                        this.playerhighscore = this.score;
                        this.score = 0;
                        this.playerhighscorename = this.playername;
                        this.playername = "";
                        try {
                            FileWriter f2 = new FileWriter(fnew, true);
                            f2.write(a);
                            f2.close();
                        } catch (Exception e) {
                            // empty catch block
                        }
                        hide.hide(fnew);
                    }
                    try {
                        Thread.sleep(14L);
                    } catch (Exception e) {
                        // empty catch block
                    }
                    this.repaint();
                    continue;
                }
                if (this.nameentered) continue;
                try {
                    Thread.sleep(14L);
                } catch (Exception e) {
                    // empty catch block
                }
                this.repaint();
                continue;
            }
            if (this.highscore) {
                try {
                    Thread.sleep(14L);
                } catch (Exception e) {
                    // empty catch block
                }
                this.repaint();
                continue;
            }
            if (this.instruction) {
                try {
                    Thread.sleep(14L);
                } catch (Exception e) {
                    // empty catch block
                }
                this.repaint();
                continue;
            }
            if (!this.credits) continue;
            try {
                Thread.sleep(14L);
            } catch (Exception e) {
                // empty catch block
            }
            this.repaint();
        } while (true);
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.black);
        g.fillRect(0, 0, 6000, 6000);
        if (!this.loaded) {
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.setColor(Color.red);
            g.drawRect(this.cx + 50 + 20 - 5, 245, 860, 60);
            g.fillRect(this.cx + 50 + 15, 245, 10, 60);
            g.fillRect(this.cx + 50 + 15, 245, 860, 5);
            g.fillRect(this.cx + 50 + 15, 300, 860, 5);
            g.fillRect(this.cx + 50 + 850 + 20, 245, 10, 60);
            g.setColor(Color.green);
            g.fillRect(this.cx + 50 + 20, 250, this.load * 85, 50);
            g.setColor(Color.blue);
            g.drawString("LOADING...", this.cx + 50 + 404, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 4, 100);
            g.setColor(Color.red);
            g.drawString("LOADING...", this.cx + 50 + 407, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 7, 100);
            g.setColor(Color.white);
            g.drawString("LOADING...", this.cx + 50 + 410, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 10, 100);
        } else if (!this.click) {
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.setColor(Color.red);
            g.drawRect(this.cx + 50 + 20 - 5, 245, 860, 60);
            g.fillRect(this.cx + 50 + 15, 245, 10, 60);
            g.fillRect(this.cx + 50 + 15, 245, 860, 5);
            g.fillRect(this.cx + 50 + 15, 300, 860, 5);
            g.fillRect(this.cx + 50 + 850 + 20, 245, 10, 60);
            g.setColor(Color.green);
            g.fillRect(this.cx + 50 + 20, 250, this.load * 85, 50);
            g.setColor(Color.blue);
            g.drawString("LOAD COMPLETE", this.cx + 50 + 404, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 4, 100);
            g.setColor(Color.red);
            g.drawString("LOAD COMPLETE", this.cx + 50 + 407, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 7, 100);
            g.setColor(Color.white);
            g.drawString("LOAD COMPLETE", this.cx + 50 + 410, 290);
            g.drawString("NOTE:RUN AS ADMINISTRATOR IF THE GAME IS IN THE ROOT DRIVE", this.cx + 10, 100);
            cur2.and();
            if (!cur2.b) {
                g.setColor(Color.blue);
                g.drawString("CLICK TO CONTINUE", this.cx + 50 + 390, 350);
                g.setColor(Color.red);
                g.drawString("CLICK TO CONTINUE", this.cx + 50 + 393, 350);
                g.setColor(Color.white);
                g.drawString("CLICK TO CONTINUE", this.cx + 50 + 396, 350);
            }
        } else if (this.menu) {
            for (int i = 0; i <= 9; ++i) {
                if (this.Shots2[i] == null) continue;
                g.drawImage(this.shot, this.Shots2[i].x + this.cx, this.Shots2[i].y, 10, 40, this);
            }
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.drawImage(this.topbanner, this.cx + 200, 100, this);
            g.setColor(new Color(134, 220, 253));
            g.fillRect(this.cx + 200, 150, 640, 500);
            g.setColor(Color.red);
            g.fillRect(this.cx + 200, 150, 200, 500);
            g.fillRect(this.cx + 655, 150, 185, 500);
            g.drawImage(this.pm.player1, this.cx + this.pm.x, this.pm.y, this);
            if (!this.newgamepressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 160, this);
                g.setColor(Color.red);
                g.drawString("NEW GAME", this.cx + 250 + 220 + 3 - 10, 180);
            } else if (this.newgamepressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 160, this);
                g.setColor(Color.blue);
                g.drawString("NEW GAME", this.cx + 250 + 220 - 10, 180);
            }
            if (!this.highscorepressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 260, this);
                g.setColor(Color.red);
                g.drawString("HIGH SCORE", this.cx + 250 + 220 + 3 - 22, 280);
            } else if (this.highscorepressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 260, this);
                g.setColor(Color.blue);
                g.drawString("HIGH SCORE", this.cx + 470 - 22, 280);
            }
            if (!this.instructionpressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 360, this);
                g.setColor(Color.red);
                g.drawString("INSTRUCTIONS", this.cx + 250 + 220 + 3 - 35, 380);
            } else if (this.instructionpressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 360, this);
                g.setColor(Color.blue);
                g.drawString("INSTRUCTIONS", this.cx + 470 - 35, 380);
            }
            if (!this.creditspressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 460, this);
                g.setColor(Color.red);
                g.drawString("CREDITS", this.cx + 250 + 220 + 3, 480);
            } else if (this.creditspressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 460, this);
                g.setColor(Color.blue);
                g.drawString("CREDITS", this.cx + 470, 480);
            }
            if (!this.gameexitpressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 560, this);
                g.setColor(Color.red);
                g.drawString("EXIT", this.cx + 250 + 220 + 3 + 5, 580);
            } else if (this.gameexitpressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 560, this);
                g.setColor(Color.blue);
                g.drawString("EXIT", this.cx + 470 + 5, 580);
            }
            if (this.gameexit) {
                g.setColor(Color.orange);
                g.fillRect(this.cx + 200, 300, 640, 300);
                g.setColor(Color.red);
                g.drawString("DO YOU REALLY WANT TO EXIT.", this.cx + 350, 350);
                g.drawString("PRESS YES TO EXIT AND NO TO RESUME THE GAME.", this.cx + 220, 400);
                if (!this.gameexityespressed) {
                    g.drawImage(this.menubutton1, this.cx + 250, 460, this);
                    g.setColor(Color.red);
                    g.drawString("YES", this.cx + 330, 480);
                } else if (this.gameexityespressed) {
                    g.drawImage(this.menubutton2, this.cx + 250, 460, this);
                    g.setColor(Color.blue);
                    g.drawString("YES", this.cx + 330, 480);
                }
                if (!this.gameexitnopressed) {
                    g.drawImage(this.menubutton1, this.cx + 250 + 350, 460, this);
                    g.setColor(Color.red);
                    g.drawString("NO", this.cx + 330 + 350, 480);
                } else if (this.gameexitnopressed) {
                    g.drawImage(this.menubutton2, this.cx + 250 + 350, 460, this);
                    g.setColor(Color.blue);
                    g.drawString("NO", this.cx + 330 + 350, 480);
                }
            }
        } else if (this.highscore) {
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.setColor(new Color(134, 220, 253));
            g.fillRect(this.cx + 200, 150, 640, 500);
            g.setColor(Color.red);
            g.drawString("PLAYER  NAME - " + this.playerhighscorename, this.cx + 250, 200);
            g.drawString("PLAYER  SCORE - " + this.playerhighscore, this.cx + 250, 250);
            if (!this.highscoreexitpressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 500, this);
                g.setColor(Color.red);
                g.drawString("EXIT", this.cx + 250 + 220 + 3, 520);
            } else if (this.highscoreexitpressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 500, this);
                g.setColor(Color.blue);
                g.drawString("EXIT", this.cx + 470, 520);
            }
        } else if (this.instruction) {
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.setColor(new Color(134, 220, 253));
            g.fillRect(this.cx + 200, 150, 640, 500);
            g.setColor(Color.red);
            g.drawString("PRESS RIGHT ARROW TO MOVE RIGHT.", this.cx + 200, 180);
            g.drawString("PRESS LEFT ARROW TO MOVE LEFT.", this.cx + 200, 210);
            g.drawString("PRESS UP ARROW TO MOVE UP.", this.cx + 200, 240);
            g.drawString("PRESS DOWN ARROW TO MOVE DOWN.", this.cx + 200, 270);
            g.drawString("PRESS SPACEBAR TO SHOOT.", this.cx + 200, 300);
            g.drawString("CURRENT HIGH SCORE IS SHOWN IN THE", this.cx + 200, 330);
            g.drawString(" TOPMOST RIGHT CORNER.", this.cx + 200, 350);
            g.drawImage(this.healthpic, this.cx + 220, 380, this);
            g.drawString(" INDICATES THE NUMBER OF LIFES.", this.cx + 250, 400);
            g.drawString("PLAYER INFORMATION IS SHOWN BELOW PLAYER", this.cx + 200, 430);
            g.drawString("-STATS", this.cx + 200, 450);
            g.drawString("POWER-UPS IS SHOWN BELOW POWER-UPS", this.cx + 200, 480);
            g.setColor(Color.black);
            g.fillRect(this.cx + 200, 185, 640, 3);
            g.fillRect(this.cx + 200, 215, 640, 3);
            g.fillRect(this.cx + 200, 245, 640, 3);
            g.fillRect(this.cx + 200, 275, 640, 3);
            g.fillRect(this.cx + 200, 305, 640, 3);
            g.fillRect(this.cx + 200, 355, 640, 3);
            g.fillRect(this.cx + 200, 405, 640, 3);
            g.fillRect(this.cx + 200, 455, 640, 3);
            g.fillRect(this.cx + 200, 485, 640, 3);
            if (!this.instructionexitpressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 500, this);
                g.setColor(Color.red);
                g.drawString("EXIT", this.cx + 250 + 220 + 3, 520);
            } else if (this.instructionexitpressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 500, this);
                g.setColor(Color.blue);
                g.drawString("EXIT", this.cx + 470, 520);
            }
        } else if (this.credits) {
            g.setColor(Color.orange);
            g.fillRect(0, 0, 6000, 50);
            g.fillRect(0, 750, 6000, 6000);
            g.setColor(new Color(134, 220, 253));
            g.fillRect(this.cx + 200, 150, 640, 500);
            g.setColor(Color.red);
            g.drawString("PROGRAMMED BY:", this.cx + 250, 200);
            g.setColor(Color.blue);
            g.drawString("ABHISEK SINGH", this.cx + 250, 220);
            g.setColor(Color.red);
            g.drawString("TESTED BY:", this.cx + 250, 350);
            g.setColor(Color.blue);
            g.drawString("ABHISEK SINGH", this.cx + 250, 370);
            g.setColor(Color.red);
            g.drawString("GRAHICS FROM:", this.cx + 560, 200);
            g.setColor(Color.blue);
            g.drawString("INTERNET ", this.cx + 560, 220);
            g.setColor(Color.red);
            g.drawString("SOUND EFFECTS FROM:", this.cx + 560, 350);
            g.setColor(Color.blue);
            g.drawString("INTERNET ", this.cx + 560, 370);
            g.setColor(Color.black);
            g.drawString("THIS IS MY FIRST MULTITHREAD GAME. ", this.cx + 300, 420);
            g.drawString("AND MY LAST GAME OF CLASS 10.", this.cx + 300, 440);
            g.setColor(Color.red);
            g.drawString("HOPE YOU LIKE THIS. ", this.cx + 500, 460);
            if (!this.creditsexitpressed) {
                g.drawImage(this.menubutton1, this.cx + 430, 500, this);
                g.setColor(Color.red);
                g.drawString("EXIT", this.cx + 250 + 220 + 3, 520);
            } else if (this.creditsexitpressed) {
                g.drawImage(this.menubutton2, this.cx + 430, 500, this);
                g.setColor(Color.blue);
                g.drawString("EXIT", this.cx + 470, 520);
            }
        } else if (this.gameon) {
            if (this.nameentered) {
                int j;
                int x;
                int j2;
                int i;
                int jk;
                int y;
                g.setColor(new Color(134, 220, 253));
                g.fillRect(0, 0, 6000, 6000);
                g.setColor(Color.black);
                g.fillRect(this.cx + 780, 120, 1000, 5);
                g.fillRect(this.cx + 800, 55, 180, 3);
                g.fillRect(this.cx + 800, 155, 180, 3);
                g.fillRect(this.cx + 780, 375, 1000, 5);
                g.fillRect(this.cx + 800, 405, 180, 3);
                g.setColor(Color.blue);
                g.drawString("HIGH SCORE", this.cx + 784, 50);
                g.drawString("NAME-" + this.playerhighscorename, this.cx + 784, 80);
                g.drawString("SCORE-" + this.playerhighscore, this.cx + 784, 100);
                g.drawString("PLAYER-STATS", this.cx + 784, 150);
                g.drawString("NAME-" + this.playername, this.cx + 784, 180);
                g.drawString("SCORE-" + this.score, this.cx + 784, 200);
                g.drawString("POWER__UPS", this.cx + 784, 400);
                g.drawString("SHIELD", this.cx + 784, 430);
                g.drawString("POWER_BOLTS", this.cx + 784, 530);
                g.drawString("STAR_POWER", this.cx + 784, 630);
                g.drawString("          =" + this.health, this.cx + 784, 250);
                g.drawString("HEALTH", this.cx + 784, 270);
                g.setColor(Color.red);
                g.drawString("HIGH SCORE", this.cx + 787, 50);
                g.drawString("NAME-" + this.playerhighscorename, this.cx + 787, 80);
                g.drawString("SCORE-" + this.playerhighscore, this.cx + 787, 100);
                g.drawString("PLAYER-STATS", this.cx + 787, 150);
                g.drawString("NAME-" + this.playername, this.cx + 787, 180);
                g.drawString("SCORE-" + this.score, this.cx + 787, 200);
                g.drawString("POWER__UPS", this.cx + 787, 400);
                g.drawString("SHIELD", this.cx + 787, 430);
                g.drawString("POWER_BOLTS", this.cx + 787, 530);
                g.drawString("STAR_POWER", this.cx + 787, 630);
                g.drawString("          =" + this.health, this.cx + 787, 250);
                g.drawString("HEALTH", this.cx + 784 + 3, 270);
                g.setColor(Color.white);
                g.drawString("HIGH SCORE", this.cx + 790, 50);
                g.drawString("NAME-" + this.playerhighscorename, this.cx + 790, 80);
                g.drawString("SCORE-" + this.playerhighscore, this.cx + 790, 100);
                g.drawString("PLAYER-STATS", this.cx + 790, 150);
                g.drawString("NAME-" + this.playername, this.cx + 790, 180);
                g.drawString("SCORE-" + this.score, this.cx + 790, 200);
                g.drawString("POWER__UPS", this.cx + 790, 400);
                g.drawString("SHIELD", this.cx + 790, 430);
                g.drawString("POWER_BOLTS", this.cx + 790, 530);
                g.drawString("STAR_POWER", this.cx + 790, 630);
                g.drawString("          =" + this.health, this.cx + 790, 250);
                g.drawString("HEALTH", this.cx + 784 + 6, 270);
                g.drawImage(this.background, this.cx, 0, this);
                g.setColor(Color.white);
                g.fillRect(this.cx + 785, 280, 200, 80);
                g.setColor(Color.red);
                g.fillRect(this.cx + 782, 277, 3, 86);
                g.fillRect(this.cx + 782, 277, 206, 3);
                g.fillRect(this.cx + 782 + 203, 277, 3, 86);
                g.fillRect(this.cx + 782, 360, 206, 3);
                if (shieldactive.active) {
                    g.setColor(Color.white);
                    g.fillRect(this.cx + 782, 432, 206, 80);
                    g.setColor(Color.red);
                    g.fillRect(this.cx + 782, 432, 3, 80);
                    g.fillRect(this.cx + 782, 432, 206, 3);
                    g.fillRect(this.cx + 782 + 203, 432, 3, 80);
                    g.fillRect(this.cx + 782, 510, 206, 3);
                    jk = shieldactive.count;
                    x = 785;
                    y = 435;
                    while (jk > 0) {
                        g.setColor(Color.green);
                        g.fillRect(this.cx + x, y, 10, 75);
                        jk -= 40;
                        x += 10;
                    }
                }
                if (boltactive.active) {
                    g.setColor(Color.white);
                    g.fillRect(this.cx + 782, 532, 206, 80);
                    g.setColor(Color.red);
                    g.fillRect(this.cx + 782, 532, 3, 80);
                    g.fillRect(this.cx + 782, 532, 206, 3);
                    g.fillRect(this.cx + 782 + 203, 532, 3, 80);
                    g.fillRect(this.cx + 782, 610, 206, 3);
                    jk = boltactive.count;
                    x = 785;
                    y = 535;
                    while (jk > 0) {
                        g.setColor(Color.green);
                        g.fillRect(this.cx + x, y, 10, 75);
                        jk -= 40;
                        x += 10;
                    }
                }
                if (staractive.active) {
                    g.setColor(Color.white);
                    g.fillRect(this.cx + 782, 637, 206, 60);
                    g.setColor(Color.red);
                    g.fillRect(this.cx + 782, 637, 3, 60);
                    g.fillRect(this.cx + 782, 637, 206, 3);
                    g.fillRect(this.cx + 782 + 203, 637, 3, 60);
                    g.fillRect(this.cx + 782, 695, 206, 3);
                    jk = staractive.count;
                    x = 785;
                    y = 640;
                    while (jk > 0) {
                        g.setColor(Color.green);
                        g.fillRect(this.cx + x, y, 10, 55);
                        jk -= 40;
                        x += 10;
                    }
                }
                g.setColor(Color.green);
                jk = this.p.hp;
                int dc = 353;
                if (jk < 100) {
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                } else if (jk < 200) {
                    while (jk > 100) {
                        g.fillRect(this.cx + 785 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                } else if (jk < 300) {
                    while (jk > 200) {
                        g.fillRect(this.cx + 785 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 100) {
                        g.fillRect(this.cx + 785 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                } else if (jk < 400) {
                    while (jk > 300) {
                        g.fillRect(this.cx + 785 + 40 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 200) {
                        g.fillRect(this.cx + 785 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 100) {
                        g.fillRect(this.cx + 785 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                } else if (jk < 500) {
                    while (jk > 400) {
                        g.fillRect(this.cx + 785 + 40 + 40 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 300) {
                        g.fillRect(this.cx + 785 + 40 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 200) {
                        g.fillRect(this.cx + 785 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 100) {
                        g.fillRect(this.cx + 785 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                } else if (jk == 500) {
                    while (jk > 400) {
                        g.fillRect(this.cx + 785 + 40 + 40 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 300) {
                        g.fillRect(this.cx + 785 + 40 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 200) {
                        g.fillRect(this.cx + 785 + 40 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 100) {
                        g.fillRect(this.cx + 785 + 40, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                    dc = 353;
                    while (jk > 0) {
                        g.fillRect(this.cx + 785, dc, 35, 7);
                        jk -= 10;
                        dc -= 8;
                    }
                }
                if (this.up.pressed && !this.gameonexit && !this.gameover) {
                    for (i = 0; i <= 16; ++i) {
                        g.drawImage(this.fire, this.cx + this.p.x + 27 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 42 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 57 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 72 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 27 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 42 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 57 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 72 - 10 + 4, this.p.y + 72 - 5, this);
                    }
                }
                if (this.down.pressed && !this.gameonexit && !this.gameover) {
                    for (i = 0; i <= 0; ++i) {
                        g.drawImage(this.fire, this.cx + this.p.x + 27 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 42 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 57 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 72 - 10 + 4, this.p.y + 72 - 5, this);
                    }
                } else {
                    for (i = 0; i <= 2; ++i) {
                        g.drawImage(this.fire, this.cx + this.p.x + 27 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 42 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 57 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 72 - 10 + 4, this.p.y + 72 - 5, this);
                    }
                }
                if (this.right.pressed && !this.gameonexit && !this.gameover) {
                    for (i = 0; i <= 3; ++i) {
                        g.drawImage(this.fire, this.cx + this.p.x + 28 - 10 + 4, this.p.y + 72 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 43 - 10 + 4, this.p.y + 75 - 5, this);
                    }
                }
                if (this.left.pressed && !this.gameonexit && !this.gameover) {
                    for (i = 0; i <= 3; ++i) {
                        g.drawImage(this.fire, this.cx + this.p.x + 58 - 10 + 4, this.p.y + 75 - 5, this);
                        g.drawImage(this.fire, this.cx + this.p.x + 73 - 10 + 4, this.p.y + 72 - 5, this);
                    }
                }
                g.drawImage(this.healthpic, 790 + this.cx, 230, this);
                g.drawImage(this.p.player1, this.cx + this.p.x, this.p.y, 100, 75, this);
                for (i = 0; i <= 9; ++i) {
                    if (this.Shots[i] == null) continue;
                    g.drawImage(this.shot, this.cx + this.Shots[i].x, this.Shots[i].y, 10, 60, this);
                }
                for (i = 0; i <= 9; ++i) {
                    for (j2 = 0; j2 <= 29; ++j2) {
                        if (this.enemy[i][j2] == null || this.enemy[i][j2].y + 150 < 0) continue;
                        g.drawImage(this.enemy[i][j2].image, this.cx + this.enemy[i][j2].x, this.enemy[i][j2].y, this.enemy[i][j2].crashx, this.enemy[i][j2].crashy, this);
                        g.drawImage(this.enemy[i][j2].image, this.cx + this.enemy[i][j2].x, this.enemy[i][j2].y, this.enemy[i][j2].crashx, this.enemy[i][j2].crashy, this);
                    }
                }
                for (i = 0; i <= 9; ++i) {
                    for (j2 = 0; j2 <= 29; ++j2) {
                        if (this.enemy[i][j2] == null || this.enemy[i][j2].identity == "asteroid" || this.enemy[i][j2].y + 150 < 0)
                            continue;
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 27 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                        g.drawImage(this.enemyjet, this.cx + this.enemy[i][j2].x + 72 - 10 + 4, this.enemy[i][j2].y - 30 + 5, this);
                    }
                }
                for (j = 0; j <= 9; ++j) {
                    if (this.shield[j] == null || this.shield[j].y + 100 <= 0) continue;
                    g.drawImage(this.sh, this.cx + this.shield[j].x, this.shield[j].y, 30, 30, this);
                }
                for (j = 0; j <= 9; ++j) {
                    if (this.bolt[j] == null || this.bolt[j].y + 100 <= 0) continue;
                    g.drawImage(this.bo, this.cx + this.bolt[j].x, this.bolt[j].y, 30, 30, this);
                }
                for (j = 0; j <= 9; ++j) {
                    if (this.star[j] == null || this.star[j].y + 100 <= 0) continue;
                    g.drawImage(this.st, this.cx + this.star[j].x, this.star[j].y, 30, 30, this);
                }
                for (i = 0; i <= 9; ++i) {
                    for (j2 = 0; j2 <= 29; ++j2) {
                        if (this.enemy[i][j2] == null || this.enemy[i][j2].identity == "asteroid" || !this.enemy[i][j2].shoot)
                            continue;
                        for (int k = 0; k <= 1; ++k) {
                            if (this.enemy[i][j2].fire[k] == null) continue;
                            g.drawImage(this.enemyfire, this.cx + this.enemy[i][j2].fire[k].x, this.enemy[i][j2].fire[k].y, 10, 35, this);
                        }
                    }
                }
                if (this.bos != null && this.bos.y + 400 > 0) {
                    g.drawImage(this.boss, this.cx + this.bos.x, this.bos.y, 150, 100, this);
                }
                if (this.bos != null) {
                    for (i = 0; i <= 1; ++i) {
                        if (this.bos.fire[i] == null) continue;
                        g.drawImage(this.enemyfire, this.cx + this.bos.fire[i].x, this.bos.fire[i].y, 10, 35, this);
                    }
                }
                if (this.bos != null && this.bos.shield) {
                    g.drawImage(this.bshield, this.cx + this.bos.x - 20, this.bos.y - 10, 180, 120, this);
                }
                if (this.bos != null && !this.bos.shield) {
                    int bx = 0;
                    bx = this.bos.x > 530 ? this.bos.x - 100 : this.bos.x + 150;
                    int by = this.bos.y;
                    int hp = this.bos.hp;
                    int dh = hp / 100;
                    g.setColor(Color.red);
                    g.fillRect(this.cx + bx, by + 10, dh, 20);
                    g.drawRect(this.cx + bx, by + 10, 60, 20);
                }
                for (i = 0; i <= 99; ++i) {
                    if (this.ds[i] == null) continue;
                    if (this.ds[i].time > 47) {
                        g.drawImage(destroyed.d1, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d1, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d1, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d1, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d1, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 44) {
                        g.drawImage(destroyed.d2, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d2, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d2, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d2, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d2, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 41) {
                        g.drawImage(destroyed.d3, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d3, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d3, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d3, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d3, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 38) {
                        g.drawImage(destroyed.d4, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d4, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d4, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d4, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d4, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 35) {
                        g.drawImage(destroyed.d5, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d5, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d5, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d5, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d5, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 32) {
                        g.drawImage(destroyed.d6, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d6, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d6, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d6, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d6, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 29) {
                        g.drawImage(destroyed.d7, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d7, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d7, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d7, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d7, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 26) {
                        g.drawImage(destroyed.d8, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d8, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d8, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d8, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d8, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 23) {
                        g.drawImage(destroyed.d9, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d9, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d9, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d9, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d9, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 20) {
                        g.drawImage(destroyed.d10, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d10, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d10, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d10, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d10, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 17) {
                        g.drawImage(destroyed.d11, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d11, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d11, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d11, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d11, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 14) {
                        g.drawImage(destroyed.d12, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d12, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d12, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d12, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d12, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 11) {
                        g.drawImage(destroyed.d13, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d13, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d13, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d13, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d13, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 8) {
                        g.drawImage(destroyed.d14, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d14, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d14, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d14, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d14, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 5) {
                        g.drawImage(destroyed.d15, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d15, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d15, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d15, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d15, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time > 2) {
                        g.drawImage(destroyed.d16, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d16, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d16, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d16, this.cx + this.ds[i].x, this.ds[i].y, this);
                        g.drawImage(destroyed.d16, this.cx + this.ds[i].x, this.ds[i].y, this);
                        continue;
                    }
                    if (this.ds[i].time <= 0) continue;
                    g.drawImage(destroyed.d17, this.cx + this.ds[i].x, this.ds[i].y, this);
                    g.drawImage(destroyed.d17, this.cx + this.ds[i].x, this.ds[i].y, this);
                    g.drawImage(destroyed.d17, this.cx + this.ds[i].x, this.ds[i].y, this);
                    g.drawImage(destroyed.d17, this.cx + this.ds[i].x, this.ds[i].y, this);
                    g.drawImage(destroyed.d17, this.cx + this.ds[i].x, this.ds[i].y, this);
                }
                if (this.p.sc() || shieldactive.active) {
                    for (i = 0; i <= 9; ++i) {
                        g.drawImage(this.shi, this.cx + this.p.x - 25, this.p.y - 20, 150, 120, this);
                    }
                }
                for (i = 0; i <= 9; ++i) {
                    if (this.pd[i] == null) continue;
                    if (this.pd[i].time > 47) {
                        g.drawImage(playerdestroyed.d1, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d1, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d1, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d1, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d1, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 44) {
                        g.drawImage(playerdestroyed.d2, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d2, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d2, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d2, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d2, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 41) {
                        g.drawImage(playerdestroyed.d3, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d3, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d3, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d3, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d3, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 38) {
                        g.drawImage(playerdestroyed.d4, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d4, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d4, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d4, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d4, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 35) {
                        g.drawImage(playerdestroyed.d5, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d5, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d5, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d5, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d5, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 32) {
                        g.drawImage(playerdestroyed.d6, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d6, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d6, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d6, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d6, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 29) {
                        g.drawImage(playerdestroyed.d7, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d7, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d7, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d7, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d7, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 26) {
                        g.drawImage(playerdestroyed.d8, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d8, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d8, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d8, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d8, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 23) {
                        g.drawImage(playerdestroyed.d9, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d9, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d9, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d9, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d9, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 20) {
                        g.drawImage(playerdestroyed.d10, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d10, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d10, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d10, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d10, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 17) {
                        g.drawImage(playerdestroyed.d11, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d11, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d11, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d11, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d11, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 14) {
                        g.drawImage(playerdestroyed.d12, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d12, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d12, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d12, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d12, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 11) {
                        g.drawImage(playerdestroyed.d13, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d13, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d13, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d13, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d13, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 8) {
                        g.drawImage(playerdestroyed.d14, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d14, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d14, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d14, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d14, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 5) {
                        g.drawImage(playerdestroyed.d15, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d15, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d15, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d15, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d15, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time > 2) {
                        g.drawImage(playerdestroyed.d16, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d16, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d16, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d16, this.cx + this.pd[i].x, this.pd[i].y, this);
                        g.drawImage(playerdestroyed.d16, this.cx + this.pd[i].x, this.pd[i].y, this);
                        continue;
                    }
                    if (this.pd[i].time <= 0) continue;
                    g.drawImage(playerdestroyed.d17, this.cx + this.pd[i].x, this.pd[i].y, this);
                    g.drawImage(playerdestroyed.d17, this.cx + this.pd[i].x, this.pd[i].y, this);
                    g.drawImage(playerdestroyed.d17, this.cx + this.pd[i].x, this.pd[i].y, this);
                    g.drawImage(playerdestroyed.d17, this.cx + this.pd[i].x, this.pd[i].y, this);
                    g.drawImage(playerdestroyed.d17, this.cx + this.pd[i].x, this.pd[i].y, this);
                }
                g.setColor(Color.black);
                g.fillRect(0, 700, 6000, 6000);
                if (this.gameover) {
                    g.setColor(Color.red);
                    g.drawString("GAME  OVER", this.cx + 300, 400);
                    g.drawString("PRESS  EXIT ", this.cx + 300, 420);
                }
                if (!this.gameonexitpressed) {
                    g.drawImage(this.menubutton1, this.cx + 430, 710, this);
                    g.setColor(Color.red);
                    g.drawString("EXIT", this.cx + 250 + 220 + 3, 730);
                } else if (this.gameonexitpressed) {
                    g.drawImage(this.menubutton2, this.cx + 430, 710, this);
                    g.setColor(Color.blue);
                    g.drawString("EXIT", this.cx + 470, 730);
                }
                if (this.gameonexit) {
                    g.setColor(Color.orange);
                    g.fillRect(this.cx + 200, 300, 640, 300);
                    g.setColor(Color.red);
                    if (!this.gameover) {
                        g.drawString("DO YOU REALLY WANT TO EXIT.", this.cx + 350, 350);
                        g.drawString("ALL PROGRESS WILL BE LOST.", this.cx + 350, 370);
                        g.drawString("PRESS YES TO EXIT AND NO TO RESUME THE GAME.", this.cx + 220, 400);
                    } else {
                        g.drawString("PRESS YES TO GO TO MAIN MENU.", this.cx + 350, 350);
                    }
                    if (!this.gameonexityespressed) {
                        g.drawImage(this.menubutton1, this.cx + 250, 460, this);
                        g.setColor(Color.red);
                        g.drawString("YES", this.cx + 330, 480);
                    } else if (this.gameonexityespressed) {
                        g.drawImage(this.menubutton2, this.cx + 250, 460, this);
                        g.setColor(Color.blue);
                        g.drawString("YES", this.cx + 330, 480);
                    }
                    if (!this.gameonexitnopressed) {
                        g.drawImage(this.menubutton1, this.cx + 250 + 350, 460, this);
                        g.setColor(Color.red);
                        g.drawString("NO", this.cx + 330 + 350, 480);
                    } else if (this.gameonexitnopressed) {
                        g.drawImage(this.menubutton2, this.cx + 250 + 350, 460, this);
                        g.setColor(Color.blue);
                        g.drawString("NO", this.cx + 330 + 350, 480);
                    }
                }
                g.setColor(Color.black);
                g.fillRect(0, 0, this.cx, 700);
            } else if (!this.nameentered) {
                g.setColor(Color.orange);
                g.fillRect(0, 0, 6000, 50);
                g.fillRect(0, 750, 6000, 6000);
                g.setColor(new Color(134, 220, 253));
                g.fillRect(this.cx + 200, 150, 640, 500);
                g.drawImage(this.textfield, this.cx + 370, 400, this);
                g.setColor(Color.red);
                g.drawString("ENTER YOUR NAME BELOW.", this.cx + 370, 300);
                g.drawString("8 CHARACTERS ARE ALLOWED MAXIMUM.", this.cx + 300, 350);
                g.drawString("PRESS ENTER TO CONTINUE.", this.cx + 300, 380);
                g.setColor(Color.black);
                g.fillRect(this.cx + 370, 305, 350, 3);
                cur.and();
                if (cur.b) {
                    g.drawString(this.playername + "|", this.cx + 380, 430);
                } else if (!cur.b) {
                    g.drawString(this.playername, this.cx + 380, 430);
                }
                if (!this.nameenterexitpressed) {
                    g.drawImage(this.menubutton1, this.cx + 430, 500, this);
                    g.setColor(Color.red);
                    g.drawString("EXIT", this.cx + 250 + 220 + 3, 520);
                } else if (this.nameenterexitpressed) {
                    g.drawImage(this.menubutton2, this.cx + 430, 500, this);
                    g.setColor(Color.blue);
                    g.drawString("EXIT", this.cx + 470, 520);
                }
            }
        }
    }

    @Override
    public void update(Graphics g) {
        if (this.i2 == null) {
            this.i2 = this.createImage(this.getSize().width, this.getSize().height);
            this.db = this.i2.getGraphics();
        }
        this.db.setColor(this.getBackground());
        this.db.fillRect(0, 0, this.getSize().width, this.getSize().height);
        this.db.setColor(this.getForeground());
        this.paint(this.db);
        g.drawImage(this.i2, 0, 0, this);
    }

    @Override
    public void mouseExited(MouseEvent a) {
    }

    @Override
    public void mouseEntered(MouseEvent a) {
    }

    @Override
    public void mouseReleased(MouseEvent a) {
        if (!this.click && a.getX() > 0) {
            this.click = true;
            boolean curchanged = false;
            this.bm.start = true;
            if (this.click) {
                if (this.menu) {
                    if (this.gameexit) {
                        if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                            this.frame.setCursor(this.hand);
                            curchanged = true;
                        }
                        if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                            this.frame.setCursor(this.hand);
                            curchanged = true;
                        }
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 160 && a.getY() < 210 && !this.gameexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 260 && a.getY() < 310 && !this.gameexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 360 && a.getY() < 410 && !this.gameexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 460 && a.getY() < 510 && !this.gameexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 560 && a.getY() < 610 && !this.gameexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                } else if (this.highscore) {
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                } else if (this.credits) {
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                } else if (this.instruction) {
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                } else if (this.gameon) {
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && !this.nameentered) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 710 && a.getY() < 760 && this.nameentered) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                }
                if (!curchanged) {
                    this.frame.setCursor(this.ship);
                }
            }
        } else if (this.menu) {
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 160 && a.getY() < 210 && this.newgamepressed) {
                this.buttonpressed.play();
                this.gameon = true;
                this.menu = false;
            }
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 260 && a.getY() < 310 && this.highscorepressed) {
                this.buttonpressed.play();
                this.highscore = true;
                this.menu = false;
            }
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 360 && a.getY() < 410 && this.instructionpressed) {
                this.buttonpressed.play();
                this.instruction = true;
                this.menu = false;
            }
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.creditspressed) {
                this.buttonpressed.play();
                this.credits = true;
                this.menu = false;
            }
            if (this.gameexit) {
                if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.gameexityespressed) {
                    this.buttonpressed.play();
                    this.frame.dispose();
                    System.exit(0);
                }
                if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.gameexitnopressed) {
                    this.buttonpressed.play();
                    this.gameexit = false;
                    this.menu = true;
                }
            }
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 560 && a.getY() < 610 && this.gameexitpressed) {
                this.buttonpressed.play();
                this.gameexit = true;
            }
        } else if (this.highscore) {
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && this.highscoreexitpressed) {
                this.buttonpressed.play();
                this.menu = true;
                this.highscore = false;
            }
        } else if (this.creditsexitpressed) {
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && this.creditsexitpressed) {
                this.buttonpressed.play();
                this.menu = true;
                this.credits = false;
            }
        } else if (this.instructionexitpressed) {
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && this.instructionexitpressed) {
                this.buttonpressed.play();
                this.menu = true;
                this.instruction = false;
            }
        } else if (this.gameon) {
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && !this.nameentered && this.nameenterexitpressed) {
                this.buttonpressed.play();
                this.gameon = false;
                this.menu = true;
                this.nameentered = false;
                this.playername = "";
            }
            if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 710 && a.getY() < 760 && this.nameentered && this.gameonexitpressed) {
                this.buttonpressed.play();
                this.gameonexit = true;
            }
            if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit && this.gameonexityespressed) {
                int i;
                this.bms.stop = 1200;
                this.bms.reset();
                this.bm.start = true;
                this.bms.start = false;
                this.buttonpressed.play();
                this.menu = true;
                this.gameon = false;
                this.nameentered = false;
                this.gameonexit = false;
                this.playername = "";
                this.bos = null;
                this.p.hp = 500;
                this.gameover = false;
                this.scorechanged = false;
                this.score = 0;
                shieldactive.count = 0;
                shieldactive.active = false;
                boltactive.count = 0;
                boltactive.active = false;
                staractive.count = 0;
                staractive.active = false;
                for (i = 0; i <= 9; ++i) {
                    this.pd[i] = null;
                }
                for (i = 0; i <= 99; ++i) {
                    this.ds[i] = null;
                }
                for (i = 0; i <= 9; ++i) {
                    this.Shots[i] = null;
                }
                for (i = 0; i <= 9; ++i) {
                    this.shield[i] = null;
                }
                for (i = 0; i <= 9; ++i) {
                    this.bolt[i] = null;
                }
                for (i = 0; i <= 9; ++i) {
                    this.star[i] = null;
                }
                this.health = 1;
                this.strategymaker.a = 0;
                this.p.x = 440;
                this.p.y = 600;
            }
            if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 46 && a.getY() < 510 && this.nameentered && this.gameonexit && this.gameonexitnopressed) {
                this.buttonpressed.play();
                this.gameonexit = false;
            }
        }
        this.newgamepressed = false;
        this.highscorepressed = false;
        this.instructionpressed = false;
        this.creditspressed = false;
        this.highscoreexitpressed = false;
        this.creditsexitpressed = false;
        this.instructionexitpressed = false;
        this.gameexitpressed = false;
        this.gameexityespressed = false;
        this.gameexitnopressed = false;
        this.nameenterexitpressed = false;
        this.gameonexitpressed = false;
        this.gameonexityespressed = false;
        this.gameonexitnopressed = false;
    }

    @Override
    public void mousePressed(MouseEvent a) {
        if (a.getButton() == 1 && this.click) {
            if (this.menu) {
                if (this.gameexit) {
                    if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                        this.gameexityespressed = true;
                    }
                    if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                        this.gameexitnopressed = true;
                    }
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 160 && a.getY() < 210 && !this.gameexit) {
                    this.newgamepressed = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 260 && a.getY() < 310 && !this.gameexit) {
                    this.highscorepressed = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 360 && a.getY() < 410 && !this.gameexit) {
                    this.instructionpressed = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 460 && a.getY() < 510 && !this.gameexit) {
                    this.creditspressed = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 560 && a.getY() < 610 && !this.gameexit) {
                    this.gameexitpressed = true;
                }
            } else if (this.highscore) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.highscoreexitpressed = true;
                }
            } else if (this.credits) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.creditsexitpressed = true;
                }
            } else if (this.instruction) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.instructionexitpressed = true;
                }
            } else if (this.gameon) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && !this.nameentered) {
                    this.nameenterexitpressed = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 710 && a.getY() < 760 && this.nameentered) {
                    this.gameonexitpressed = true;
                }
                if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                    this.gameonexityespressed = true;
                }
                if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                    this.gameonexitnopressed = true;
                }
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent a) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (this.click) {
            if (this.gameon && !this.nameentered && this.playername.length() <= 7 && (e.getKeyCode() >= 48 && e.getKeyCode() <= 57 || e.getKeyCode() >= 65 && e.getKeyCode() <= 90 || e.getKeyCode() >= 95 && e.getKeyCode() <= 122)) {
                char ch = ("" + e.getKeyChar()).charAt(0);
                this.playername = this.playername + ch;
            }
            if (this.gameon && !this.nameentered && e.getKeyCode() == 8 && this.playername != "") {
                String pas3 = "";
                for (int i = 0; i <= this.playername.length() - 2; ++i) {
                    pas3 = pas3 + this.playername.charAt(i);
                }
                this.playername = pas3;
            }
            if (this.gameon && !this.nameentered && e.getKeyCode() == 10) {
                this.bm.stop = 1200;
                this.bm.reset();
                this.bm.start = false;
                this.bms.start = true;
                this.nameentered = true;
                this.robot.mouseMove(200, 740);
                if (this.playername == "") {
                    this.playername = "nameless";
                }
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent a) {
        boolean curchanged = false;
        if (this.click) {
            if (this.menu) {
                if (this.gameexit) {
                    if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                    if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510) {
                        this.frame.setCursor(this.hand);
                        curchanged = true;
                    }
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 160 && a.getY() < 210 && !this.gameexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 260 && a.getY() < 310 && !this.gameexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 360 && a.getY() < 410 && !this.gameexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 460 && a.getY() < 510 && !this.gameexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 560 && a.getY() < 610 && !this.gameexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
            } else if (this.highscore) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
            } else if (this.credits) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
            } else if (this.instruction) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
            } else if (this.gameon) {
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 500 && a.getY() < 550 && !this.nameentered) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 430 + this.cx && a.getX() < 620 + this.cx && a.getY() >= 710 && a.getY() < 760 && this.nameentered) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 250 + this.cx && a.getX() < 440 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
                if (a.getX() >= 600 + this.cx && a.getX() < 790 + this.cx && a.getY() >= 460 && a.getY() < 510 && this.nameentered && this.gameonexit) {
                    this.frame.setCursor(this.hand);
                    curchanged = true;
                }
            }
            if (!curchanged) {
                this.frame.setCursor(this.ship);
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    public int nextd() {
        int k = 0;
        for (int i = 0; i <= 99; ++i) {
            if (this.ds[i] != null) continue;
            k = i;
            break;
        }
        return k;
    }
}

