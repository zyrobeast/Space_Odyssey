//Author =Abhisek Singh
class playershots {
    int x = 0;
    int y = 0;
    int damage;

    public playershots(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move() {
        this.y -= 5;
    }
}

