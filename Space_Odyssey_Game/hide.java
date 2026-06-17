/*
 * Decompiled with CFR 0_132.
 */

import java.io.File;

class hide {
    hide() {
    }

    static void hide(File file) {
        try {
            Process p = Runtime.getRuntime().exec("attrib +h " + file.getPath());
            p.waitFor();
        } catch (Exception e) {
            // empty catch block
        }
    }
}

