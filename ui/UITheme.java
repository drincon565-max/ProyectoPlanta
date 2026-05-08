package ui;

import java.awt.*;

public final class UITheme {
    private UITheme() {}

    public static final Color BG_DARK        = new Color(15, 22, 15);
    public static final Color BG_CARD        = new Color(22, 33, 22);
    public static final Color BG_CARD2       = new Color(28, 40, 28);
    public static final Color GREEN_PRIMARY  = new Color(74, 187, 98);
    public static final Color GREEN_LIGHT    = new Color(120, 220, 140);
    public static final Color GREEN_MUTED    = new Color(52, 120, 68);
    public static final Color ACCENT_YELLOW  = new Color(230, 200, 80);
    public static final Color ACCENT_RED     = new Color(210, 80, 80);
    public static final Color TEXT_PRIMARY   = new Color(220, 240, 220);
    public static final Color TEXT_MUTED     = new Color(130, 170, 130);
    public static final Color BORDER_COLOR   = new Color(45, 70, 45);

    public static final Font FONT_TITLE      = new Font("Georgia", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE   = new Font("Dialog",  Font.PLAIN, 12);
    public static final Font FONT_SECTION    = new Font("Dialog",  Font.BOLD,  12);
    public static final Font FONT_KEY        = new Font("Dialog",  Font.BOLD,  12);
    public static final Font FONT_VALUE      = new Font("Dialog",  Font.PLAIN, 12);
    public static final Font FONT_BODY       = new Font("Dialog",  Font.PLAIN, 12);
    public static final Font FONT_BUTTON     = new Font("Dialog",  Font.BOLD,  12);
    public static final Font FONT_ICON       = new Font("Serif",   Font.PLAIN, 32);

    public static final int  BORDER_RADIUS   = 8;
    public static final int  PADDING_DEFAULT = 14;
    public static final int  BUTTON_HEIGHT   = 40;
}
