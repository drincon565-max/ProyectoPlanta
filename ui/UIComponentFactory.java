package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public final class UIComponentFactory {
    private UIComponentFactory() {}

    public static JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = isEnabled()
                    ? (getModel().isRollover() ? bgColor.brighter() : bgColor)
                    : new Color(50, 70, 50);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), UITheme.BORDER_RADIUS, UITheme.BORDER_RADIUS);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(UITheme.FONT_BUTTON);
        btn.setForeground(UITheme.BG_DARK);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, UITheme.BUTTON_HEIGHT));
        return btn;
    }

    public static JLabel createKeyLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UITheme.FONT_KEY);
        l.setForeground(UITheme.TEXT_MUTED);
        return l;
    }

    public static JLabel createValueLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UITheme.FONT_VALUE);
        l.setForeground(UITheme.TEXT_PRIMARY);
        return l;
    }

    public static JTextArea createTextArea() {
        JTextArea ta = new JTextArea();
        ta.setFont(UITheme.FONT_BODY);
        ta.setForeground(UITheme.TEXT_PRIMARY);
        ta.setBackground(UITheme.BG_CARD2);
        ta.setCaretColor(UITheme.GREEN_PRIMARY);
        ta.setEditable(false);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        return ta;
    }

    public static JScrollPane createScrollPane(JComponent content) {
        JScrollPane sp = new JScrollPane(content);
        sp.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1));
        sp.getViewport().setBackground(UITheme.BG_CARD2);
        sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        return sp;
    }

    public static Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(UITheme.PADDING_DEFAULT, 18, UITheme.PADDING_DEFAULT, 18)
        );
    }

    public static JLabel createSectionTitle(String text, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(UITheme.FONT_SECTION);
        l.setForeground(color);
        l.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR));
        return l;
    }
}
