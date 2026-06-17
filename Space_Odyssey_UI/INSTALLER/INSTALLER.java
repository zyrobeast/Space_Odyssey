import java.io.File;

class INSTALLER {
    INSTALLER() {
    }

    public static void main(String[] args) {
        double k = Math.random();
        try {
            File old = new File("C://sogamein.spaceodyssey");
            old.delete();
            File file = new File("C://sogamein.spaceodyssey");
            file.createNewFile();
            hide(file);

            try {
                java.io.FileWriter f2 = new java.io.FileWriter(file, true);
                f2.write(k + "\r\n");
                f2.close();
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }


        File old = new File("images/gameinfo.spaceodyssey");
        if (old.exists()) {
            old.delete();
        }
        try {
            File file = new File("images/gameinfo.spaceodyssey");
            file.createNewFile();
            hide(file);
        } catch (Exception e) {
        }


        String a = k + "\r\n" + "Abhisek" + "\r\n" + "200";
        File fnew = new File("images/gameinfo.spaceodyssey");
        try {
            java.io.FileWriter f2 = new java.io.FileWriter(fnew, true);
            f2.write(a);
            f2.close();
        } catch (Exception e) {
        }


        System.exit(0);
    }

    static void hide(File file) {
        try {
            Process p = Runtime.getRuntime().exec("attrib +h " + file.getPath());
            p.waitFor();
        } catch (Exception e) {
        }
    }
}
