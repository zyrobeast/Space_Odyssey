//Author =Abhisek Singh

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class key
        implements KeyListener {
    int key;
    boolean pressed;

    public key(int key2) {
        this.key = key2;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == this.key) {
            this.pressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == this.key) {
            this.pressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}

