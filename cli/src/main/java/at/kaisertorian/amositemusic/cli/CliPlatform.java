package at.kaisertorian.amositemusic.cli;

import at.kaisertorian.amositemusic.AmositeMusic;
import at.kaisertorian.amositemusic.interfaces.AudioPlayer;
import at.kaisertorian.amositemusic.interfaces.GuiManager;
import at.kaisertorian.amositemusic.interfaces.Platform;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.SimpleTheme;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.MouseCaptureMode;
import com.googlecode.lanterna.terminal.Terminal;
import org.w3c.dom.Text;

import java.io.IOException;
import java.util.Arrays;
import java.util.SimpleTimeZone;


public class CliPlatform implements Platform {
    private final AmositeMusic amositeMusic = new AmositeMusic(this);

    private final AudioPlayer audioPlayer = new CliAudioPlayer();
    public CliPlatform() throws IOException {
    }

    private final GuiManager guiManager = new CliGuiManager(this);

    @Override
    public AudioPlayer getAudioPlayer() {
        return audioPlayer;
    }

    @Override
    public GuiManager getGuiManager() {
        return guiManager;
    }

    @Override
    public AmositeMusic getAmusiteMusic() {
        return amositeMusic;
    }

    public static void main(String[] args) throws IOException {
        CliPlatform platform = new CliPlatform();
        platform.guiManager.startUI();
//
//        // Theme
//        TextColor bgDark = TextColor.Factory.fromString("#1E1E2E");
//        TextColor fgLight = TextColor.Factory.fromString("#CDD6F4");
//        SimpleTheme modernTheme = new SimpleTheme(fgLight, bgDark);
//        modernTheme.getDefinition(null).setCharacter("TOP_RIGHT_CORNER", '╮');
//        modernTheme.getDefinition(null).setCharacter("TOP_LEFT_CORNER", '╭');
//        modernTheme.getDefinition(null).setCharacter("BOTTOM_RIGHT_CORNER", '╯');
//        modernTheme.getDefinition(null).setCharacter("BOTTOM_LEFT_CORNER", '╰');
//
//
//        Terminal terminal = new DefaultTerminalFactory().setMouseCaptureMode(MouseCaptureMode.CLICK_RELEASE_DRAG).createTerminal();
//        Screen screen = new TerminalScreen(terminal);
//        screen.startScreen();
//
//        BasicWindow mainWindow = new BasicWindow();
//        mainWindow.setTheme(modernTheme);
//        mainWindow.setHints(Arrays.asList(Window.Hint.FULL_SCREEN, Window.Hint.NO_DECORATIONS));
//
//        Panel mainPanel = new Panel();
//        mainPanel.setTheme(modernTheme);
//        mainPanel.setLayoutManager(new LinearLayout(Direction.HORIZONTAL));
//        mainWindow.setComponent(mainPanel);
//
//        Panel listPanel = new Panel();
//        listPanel.setTheme(modernTheme);
//        listPanel.setPreferredSize(new TerminalSize(20,1));
//        listPanel.setLayoutManager(new LinearLayout(Direction.VERTICAL));
////        listPanel.addComponent(new Label("Test"));
////        listPanel.addComponent(new Label("Test 2"));
////        listPanel.addComponent(new Label("Test 3"));
//
//        Panel infoPanel = new Panel();
//        infoPanel.setLayoutManager(new LinearLayout(Direction.VERTICAL));
////        infoPanel.addComponent(new Label("Info 1"));
////        infoPanel.addComponent(new Label("Info 22⅔ 2323232sdfsdfasdfasdfasdfasdf3232"));
//
//        mainPanel.addComponent(listPanel);
////        mainPanel.addComponent(
////                listPanel.withBorder(Borders.singleLine("Test")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.None))
////        );
//
////        mainPanel.addComponent(infoPanel);
//        mainPanel.addComponent(
//                infoPanel.withBorder(Borders.singleLine("Info")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.CanGrow))
//        );
//
//        // Create gui and start gui
//        MultiWindowTextGUI gui = new MultiWindowTextGUI(screen, new DefaultWindowManager(), new EmptySpace(TextColor.ANSI.BLUE));
//        gui.addWindowAndWait(mainWindow);

    }


}
