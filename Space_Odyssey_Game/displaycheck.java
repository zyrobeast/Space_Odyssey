//Author =Abhisek Singh

import java.awt.*;

class displaycheck {
    displaycheck() {
    }

    public static boolean check(DisplayMode mode1, DisplayMode mode2) {
        if (mode1.getWidth() != mode2.getWidth() || mode1.getHeight() != mode2.getHeight()) {
            return false;
        }
        if (mode1.getBitDepth() != -1 && mode2.getBitDepth() != -1 && mode1.getBitDepth() != mode2.getBitDepth()) {
            return false;
        }
        if (mode1.getRefreshRate() != 0 && mode2.getRefreshRate() != 0 && mode1.getRefreshRate() != mode2.getRefreshRate()) {
            return false;
        }
        return true;
    }

    public static DisplayMode findFirstCompatibleMode(DisplayMode[] modes) {
        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice device = env.getDefaultScreenDevice();
        DisplayMode[] goodModes = device.getDisplayModes();
        for (int i = 0; i < modes.length; ++i) {
            for (int j = 0; j < goodModes.length; ++j) {
                if (!displaycheck.check(modes[i], goodModes[j])) continue;
                return modes[i];
            }
        }
        return null;
    }
}

