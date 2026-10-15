package at.kaisertorian.amositemusic.cli.ui;

import at.kaisertorian.amositemusic.interfaces.Platform;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.Theme;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.Window;

import java.awt.*;
import java.util.Arrays;

public class MainScreen extends Scene {

    private final Platform platform;


    private Panel categoryList;
    private Panel categoryContent;
    private Panel songInfo;
    private Panel playBar;


    public MainScreen(Platform platform) {
        super(platform);
        this.platform = platform;
    }

    @Override
    public void initScene() {

        Panel baseLayout = new Panel();
        baseLayout.setLayoutManager(new LinearLayout(Direction.VERTICAL));

        Panel horizontalLayout = new Panel();
        horizontalLayout.setLayoutManager(new LinearLayout(Direction.HORIZONTAL));


        categoryList = new Panel();
        categoryList.setTheme(super.getTheme());
        categoryList.setLayoutManager(new LinearLayout(Direction.VERTICAL));
        categoryList.setPreferredSize(new TerminalSize(20,1));
        categoryList.addComponent(new Label("Test"));
        categoryList.addComponent(new Label("Test2"));

        categoryContent = new Panel();
        categoryContent.setTheme(super.getTheme());
        categoryContent.setLayoutManager(new LinearLayout(Direction.VERTICAL));
        categoryContent.setPreferredSize(new TerminalSize(40,1));

        songInfo = new Panel();
        songInfo.setTheme(super.getTheme());
        songInfo.setLayoutManager(new LinearLayout(Direction.VERTICAL));
        songInfo.setPreferredSize(new TerminalSize(30,1));


        playBar = new Panel();
        playBar.setTheme(super.getTheme());
        playBar.setLayoutManager(new LinearLayout(Direction.VERTICAL));
        ProgressBar progressBar = new ProgressBar(0, 100);
        progressBar.setValue(50);
        playBar.addComponent(progressBar);
        playBar.setPreferredSize(new TerminalSize(1,2));


        horizontalLayout.addComponent(categoryList.withBorder(Borders.singleLine("Category")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.None)));
        horizontalLayout.addComponent(categoryContent.withBorder(Borders.singleLine("Songs")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.CanGrow)));
        horizontalLayout.addComponent(songInfo.withBorder(Borders.singleLine("Info")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.None)));

        baseLayout.addComponent(horizontalLayout.setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.CanGrow)));
        baseLayout.addComponent(playBar.withBorder(Borders.singleLine("player")).setLayoutData(LinearLayout.createLayoutData(LinearLayout.Alignment.Fill, LinearLayout.GrowPolicy.None)));

        getWindow().setComponent(baseLayout);
        getWindow().setHints(Arrays.asList(Window.Hint.FULL_SCREEN, Window.Hint.NO_DECORATIONS));

    }
}
