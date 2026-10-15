package at.kaisertorian.amositemusic.cli;

import at.kaisertorian.amositemusic.cli.ui.MainScreen;
import at.kaisertorian.amositemusic.cli.ui.Scene;
import at.kaisertorian.amositemusic.interfaces.GuiManager;
import at.kaisertorian.amositemusic.interfaces.Platform;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.gui2.DefaultWindowManager;
import com.googlecode.lanterna.gui2.EmptySpace;
import com.googlecode.lanterna.gui2.MultiWindowTextGUI;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.MouseCaptureMode;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class CliGuiManager implements GuiManager  {


    private final Platform platform;
    private Terminal terminal;
    private Screen screen;

    private Scene activeScene;

    public Screen getScreen() {
        return screen;
    }

    public CliGuiManager(Platform platform) {

        this.platform = platform;
    }


    public void startUI() throws IOException {
        terminal = new DefaultTerminalFactory().setMouseCaptureMode(MouseCaptureMode.CLICK_RELEASE_DRAG).createTerminal();
        screen = new TerminalScreen(terminal);
        screen.startScreen();

        changeScene(new MainScreen(platform));
    }

    public void changeScene(Scene newScene) {
        if  (activeScene != null) {
            activeScene.removeScene();
        }
        activeScene = newScene;
        activeScene.initScene();

        MultiWindowTextGUI gui = new MultiWindowTextGUI(screen, new DefaultWindowManager(), new EmptySpace(TextColor.ANSI.BLUE));
        gui.addWindowAndWait(activeScene.getWindow());

    }




}
