//Author =Abhisek Singh

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;

class imagedecoder {
    imagedecoder() {
    }

    public static Image getImage(String loc, int x, int y) {
        BufferedImage image = new BufferedImage(x, y, 2);
        BufferedImage im = null;
        try {
            FileReader file = new FileReader(loc);
            BufferedReader b = new BufferedReader(file);
            for (int i = 0; i < y; ++i) {
                for (int j = 0; j < x; ++j) {
                    int p = Integer.parseInt(b.readLine());
                    image.setRGB(j, i, p);
                }
            }
            im = image;
            b.close();
        } catch (Exception e) {
            System.exit(0);
        }
        return im;
    }
}

