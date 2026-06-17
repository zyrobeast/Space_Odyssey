import java.io.File;

class UNINSTALLER {
    UNINSTALLER() {
    }

    public static void main(String[] args) {
        try {
            File file = new File("C://sogamein.spaceodyssey");
            file.delete();
        } catch (Exception e) {
        }


        System.exit(0);
    }
}
