package at.kaisertorian.amositemusic.cli.ui;

import at.kaisertorian.amositemusic.interfaces.Platform;
import com.googlecode.lanterna.graphics.Theme;
import com.googlecode.lanterna.gui2.BasicWindow;
import com.googlecode.lanterna.gui2.Window;

public class Scene {

    final Platform platform;
    private Window window;
    private Theme theme;

    public Scene(Platform platform) {
        this.platform = platform;
        window = new BasicWindow();
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }

    public Theme getTheme() {
        return theme;
    }

    public Window getWindow() {
        return window;
    }

    public void removeScene() {
        window.close();
    }

    public void initScene() {

    }

}
