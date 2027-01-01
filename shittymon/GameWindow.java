package shittymon;

import javax.swing.*;
import java.awt.*;
import java.io.File;

// Battle window: connects battle logic (Battle) with buttons, HP bars, and the log
public class GameWindow extends JFrame {
    private final CreatureCatalog catalog;
    private final Battle battle; // Ready battle instance passed from Menu
    private final JLabel playerSprite = new JLabel("", SwingConstants.CENTER);
    private final JLabel enemySprite = new JLabel("", SwingConstants.CENTER);
    private final JLabel playerInfo = new JLabel();
    private final JLabel enemyInfo = new JLabel();
    private final HpBarPanel playerHpBar = new HpBarPanel();
    private final HpBarPanel enemyHpBar = new HpBarPanel();
    private final JTextArea logArea = new JTextArea(8, 40);
    private final JButton[] moveButtons = new JButton[4];
    private boolean battleEndShown = false; // Prevents duplicate end-of-battle dialogs

    public GameWindow(Battle battle , CreatureCatalog catalog) {
        this.battle = battle;
        this.catalog= catalog;

        // Set up the frame and split it into 3 zones: stats on top, log in center, controls at bottom
        setTitle("Shittymon - Battle");
        setSize(620, 560);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(buildStatsPanel(), BorderLayout.NORTH);
        add(buildLogPanel(), BorderLayout.CENTER);
        add(buildBottomPanel(), BorderLayout.SOUTH);

        // Show starting HP, labels, and PP before the first click
        refreshUI();
    }

    // Top panel: sprites, names, types, HP text, and HP bars for both creatures
    private JPanel buildStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 12, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));

        playerSprite.setPreferredSize(new Dimension(96, 96));
        enemySprite.setPreferredSize(new Dimension(96, 96));

        panel.add(playerSprite);
        panel.add(enemySprite);
        panel.add(playerInfo);
        panel.add(enemyInfo);
        panel.add(playerHpBar);
        panel.add(enemyHpBar);
        return panel;
    }

    // Center panel: scrollable read-only history of turns
    private JScrollPane buildLogPanel() {
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Battle Log"));
        return scroll;
    }

    // Bottom panel: 4 attack buttons for the player + button to return to the menu
    private JPanel buildBottomPanel() {
        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        JPanel movesPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        Move[] moves = battle.getPlayer().getMoves(); // A creature always has exactly 4 moves

        for (int i = 0; i < 4; i++) {
            Move move = moves[i];
            JButton btn = new JButton(formatMoveLabel(move));
            btn.addActionListener(e -> onMoveSelected(move));
            moveButtons[i] = btn;
            movesPanel.add(btn);
        }

        JButton backBtn = new JButton("Back to Menu");
        backBtn.addActionListener(e -> {
            new Menu(catalog).setVisible(true);
            dispose();
        });

        bottom.add(movesPanel, BorderLayout.CENTER);
        bottom.add(backBtn, BorderLayout.SOUTH);
        return bottom;
    }

    // One turn: send the chosen move to Battle and redraw the screen
    private void onMoveSelected(Move move) {
        if (battle.isOver()) {
            return;
        }
        battle.playTurn(move);
        refreshUI();
    }

    // Refresh the screen after start or turn: sprites, HP, PP on buttons, log, and win check
    private void refreshUI() {
        Creature player = battle.getPlayer();
        Creature enemy = battle.getEnemy();

        updateSprite(playerSprite, player);
        updateSprite(enemySprite, enemy);

        updateHpBar(playerHpBar, player);
        updateHpBar(enemyHpBar, enemy);

        playerInfo.setText(formatCreatureHeader("Player", player));
        enemyInfo.setText(formatCreatureHeader("Enemy", enemy));

        // Refresh PP counts because moves may have been used
        Move[] moves = player.getMoves();
        for (int i = 0; i < 4; i++) {
            moveButtons[i].setText(formatMoveLabel(moves[i]));
        }

        // Append new messages from this turn and scroll to the bottom
        for (String msg : battle.getLastMessages()) {
            logArea.append(msg + "\n");
        }
        logArea.setCaretPosition(logArea.getDocument().getLength());

        // Once a creature faints, disable attack buttons and announce the winner once
        if (battle.isOver()) {
            for (JButton btn : moveButtons) {
                btn.setEnabled(false);
            }
            if (!battleEndShown) {
                battleEndShown = true;
                Creature winner = battle.getWinner();
                catalog.save(); //saving after every battle
                String text = (winner != null) ? ("Winner: " + winner.getName() + "!") : "Battle over!";
                logArea.append("=== " + text + " ===\n");
                JOptionPane.showMessageDialog(this, text);
            }
        }
    }

    private void updateSprite(JLabel label, Creature c) {
        String path = c.getSpritePath();
        if (path == null || path.isBlank()) {
            label.setIcon(null);
            label.setText("[no sprite]");
            return;
        }

        File file = new File(path);
        if (!file.exists()) {
            label.setIcon(null);
            label.setText("[missing: " + path + "]");
            return;
        }

        ImageIcon icon = new ImageIcon(file.getAbsolutePath());
        Image scaled = icon.getImage().getScaledInstance(96, 96, Image.SCALE_SMOOTH);
        label.setText(null);
        label.setIcon(new ImageIcon(scaled));
    }

    private String formatCreatureHeader(String role, Creature c) {
        int maxHp = Math.max(1, c.getMaxHp());
        int currentHp = Math.max(0, Math.min(maxHp, c.getCurrenthp()));
        return role + ": " + c.getName() + " [" + c.getType() + "] — " + currentHp + "/" + maxHp + " HP";
    }

    // Attack button label: move name and current/max PP
    private String formatMoveLabel(Move m) {
        return m.getMove_name() + " (" + m.getCurrentpp() + "/" + m.getMaxpp() + ")";
    }

    // Fit the HP bar to real values and tint by remaining HP ratio
    private void updateHpBar(HpBarPanel bar, Creature c) {
        int maxHp = Math.max(1, c.getMaxHp());
        int currentHp = Math.max(0, Math.min(maxHp, c.getCurrenthp()));
        bar.setHp(currentHp, maxHp);
    }

    private static class HpBarPanel extends JPanel {
        private int currentHp = 1;
        private int maxHp = 1;

        HpBarPanel() {
            setPreferredSize(new Dimension(240, 20));
            setOpaque(false);
        }

        void setHp(int currentHp, int maxHp) {
            this.maxHp = Math.max(1, maxHp);
            this.currentHp = Math.max(0, Math.min(this.maxHp, currentHp));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = Math.min(getHeight(), 20);
            int y = (getHeight() - h) / 2;
            int arc = h;

            // Track
            g2.setColor(new Color(225, 228, 232));
            g2.fillRoundRect(0, y, w, h, arc, arc);

            // Fill
            double ratio = (double) currentHp / maxHp;
            int fillW = (int) Math.round(w * ratio);

            Color fillColor;
            if (ratio > 0.5) {
                fillColor = new Color(46, 160, 67);   // green
            } else if (ratio > 0.25) {
                fillColor = new Color(210, 153, 34);  // yellow
            } else {
                fillColor = new Color(207, 34, 46);   // red
            }

            if (fillW > 0) {
                g2.setColor(fillColor);
                g2.fillRoundRect(0, y, fillW, h, arc, arc);
            }

            // Subtle border
            g2.setColor(new Color(190, 195, 202));
            g2.drawRoundRect(0, y, w - 1, h - 1, arc, arc);

            g2.dispose();
        }

    }
}
