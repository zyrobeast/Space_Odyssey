//Author =Abhisek Singh
class enemyshots {
    int x = 0;
    int y = 0;

    public enemyshots(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move() {
        this.y += 10;
    }
}

