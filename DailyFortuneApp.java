import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.Random;

public class DailyFortuneApp {
    private JTextField nameField;
    private JTextField numberField;
    private JComboBox<String> categoryBox;
    private JTextArea resultArea;
    private JButton drawButton;
    private TarotCardPanel tarotCardPanel;

    private final Random random = new Random();

    private final String[] luckyColors = {
        "Lavender", "Sage Green", "Soft Blue", "Peach", "Gold"
    };

    private final String[] luckyTimes = {
        "9:00–11:00 AM",
        "12:00–2:00 PM",
        "3:00–5:00 PM",
        "6:00–8:00 PM"
    };

    private final TarotCard[] tarotCards = {
        new TarotCard("The Star", "Hope", "✦", new Color(105, 140, 190)),
        new TarotCard("The Sun", "Confidence", "☼", new Color(220, 164, 65)),
        new TarotCard("The Magician", "Initiative", "✧", new Color(145, 100, 170)),
        new TarotCard("The Hermit", "Reflection", "☾", new Color(95, 120, 125)),
        new TarotCard("Wheel of Fortune", "New possibilities", "◎",
                      new Color(190, 115, 125))
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DailyFortuneApp app = new DailyFortuneApp();
            app.createWindow();
        });
    }

    private void createWindow() {
        Color background = new Color(246, 243, 252);
        Color purple = new Color(112, 84, 155);
        Color textColor = new Color(45, 39, 56);
        Color mutedColor = new Color(120, 111, 133);
        Color borderColor = new Color(224, 218, 235);

        JFrame frame = new JFrame("Daily Tarot Fortune");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 820);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(24, 32, 24, 32));

        JLabel titleLabel = new JLabel("Daily Tarot Fortune");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(textColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel =
            new JLabel("A practical nudge with a little luck.");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitleLabel.setForeground(mutedColor);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(18));

        JPanel formCard = new JPanel();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(new CompoundBorder(
            new LineBorder(borderColor, 1, true),
            new EmptyBorder(16, 20, 16, 20)
        ));
        formCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        formCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 250));

        JLabel nameLabel = createLabel("Your name", textColor);
        nameField = new JTextField();
        styleInputField(nameField, borderColor);

        JLabel numberLabel =
            createLabel("Pick a number from 1 to 99", textColor);
        numberField = new JTextField();
        styleInputField(numberField, borderColor);

        JLabel categoryLabel = createLabel("Choose a topic", textColor);
        String[] categories = {
            "Study", "Career", "Relationships", "General"
        };
        categoryBox = new JComboBox<>(categories);
        categoryBox.setFont(new Font("SansSerif", Font.PLAIN, 15));
        categoryBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        categoryBox.setBackground(Color.WHITE);

        formCard.add(nameLabel);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(nameField);
        formCard.add(Box.createVerticalStrut(10));

        formCard.add(numberLabel);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(numberField);
        formCard.add(Box.createVerticalStrut(10));

        formCard.add(categoryLabel);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(categoryBox);

        mainPanel.add(formCard);
        mainPanel.add(Box.createVerticalStrut(14));

        tarotCardPanel = new TarotCardPanel();
        tarotCardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarotCardPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 165));
        tarotCardPanel.showBack();

        mainPanel.add(tarotCardPanel);
        mainPanel.add(Box.createVerticalStrut(12));

        drawButton = new JButton("Draw My Card");
        drawButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        drawButton.setForeground(Color.WHITE);
        drawButton.setBackground(purple);
        drawButton.setFocusPainted(false);
        drawButton.setBorderPainted(false);
        drawButton.setOpaque(true);
        drawButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        drawButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        drawButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        drawButton.addActionListener(event -> showFortune());

        mainPanel.add(drawButton);
        mainPanel.add(Box.createVerticalStrut(14));

        JLabel resultLabel = new JLabel("YOUR READING");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        resultLabel.setForeground(purple);
        resultLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        resultArea = new JTextArea(
            "Enter your details, choose a topic, and draw a card."
        );
        resultArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        resultArea.setForeground(textColor);
        resultArea.setBackground(Color.WHITE);
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setBorder(new EmptyBorder(12, 12, 12, 12));

        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setBorder(new LineBorder(borderColor, 1, true));
        resultScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));

        mainPanel.add(resultLabel);
        mainPanel.add(Box.createVerticalStrut(6));
        mainPanel.add(resultScroll);

        frame.setContentPane(mainPanel);
        frame.setVisible(true);
    }

    private JLabel createLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(color);
        return label;
    }

    private void styleInputField(JTextField field, Color borderColor) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setBorder(new CompoundBorder(
            new LineBorder(borderColor, 1, true),
            new EmptyBorder(7, 10, 7, 10)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
    }

    private void showFortune() {
        String name = nameField.getText().trim();
        String numberText = numberField.getText().trim();

        if (name.isEmpty() || numberText.isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Please enter your name and a number.",
                "Missing information",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int luckyNumber;

        try {
            luckyNumber = Integer.parseInt(numberText);
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(
                null,
                "Please enter a whole number from 1 to 99.",
                "Invalid number",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (luckyNumber < 1 || luckyNumber > 99) {
            JOptionPane.showMessageDialog(
                null,
                "Your number must be between 1 and 99.",
                "Number out of range",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String category = (String) categoryBox.getSelectedItem();

        startCardAnimation(name, luckyNumber, category);
    }

    private void startCardAnimation(
        String name,
        int luckyNumber,
        String category
    ) {
        drawButton.setEnabled(false);
        resultArea.setText("Shuffling the cards...");
        tarotCardPanel.showBack();

        int[] animationStep = {0};

        Timer timer = new Timer(120, null);

        timer.addActionListener(event -> {
            if (animationStep[0] < 12) {
                if (animationStep[0] % 2 == 0) {
                    tarotCardPanel.showBack();
                } else {
                    TarotCard temporaryCard =
                        tarotCards[random.nextInt(tarotCards.length)];
                    tarotCardPanel.showCard(temporaryCard);
                }

                animationStep[0]++;
            } else {
                timer.stop();

                TarotCard finalCard =
                    tarotCards[random.nextInt(tarotCards.length)];

                tarotCardPanel.showCard(finalCard);
                displayReading(name, luckyNumber, category, finalCard);

                drawButton.setEnabled(true);
            }
        });

        timer.start();
    }

    private void displayReading(
        String name,
        int luckyNumber,
        String category,
        TarotCard card
    ) {
        String fortune = getRandomFortune(category);
        String smallStep = getRandomSmallStep(category);
        String luckyColor = luckyColors[random.nextInt(luckyColors.length)];
        String luckyTime = luckyTimes[random.nextInt(luckyTimes.length)];

        String message =
            "Hello, " + name + "!\n\n"
            + "YOUR CARD: " + card.name + "\n"
            + "Theme: " + card.keyword + "\n\n"
            + category.toUpperCase() + " FORTUNE\n"
            + fortune + "\n\n"
            + "A SMALL STEP\n"
            + smallStep + "\n\n"
            + "Lucky number: " + luckyNumber + "\n"
            + "Lucky color: " + luckyColor + "\n"
            + "Lucky time: " + luckyTime;

        resultArea.setText(message);
        resultArea.setCaretPosition(0);
    }

    private String getRandomFortune(String category) {
        String[] messages;

        switch (category) {
            case "Study":
                messages = new String[] {
                    "Small, focused effort will take you further than waiting for the perfect moment.",
                    "A tricky topic may become clearer once you break it into smaller parts.",
                    "You are closer to understanding the material than you think."
                };
                break;

            case "Career":
                messages = new String[] {
                    "A thoughtful follow-up could open the door to a useful conversation.",
                    "Your next opportunity may come from a skill you already use every day.",
                    "A small step toward a goal can help you build real momentum."
                };
                break;

            case "Relationships":
                messages = new String[] {
                    "A sincere check-in can make a conversation feel easier.",
                    "Listening carefully may bring you closer to someone today.",
                    "A kind message can make an ordinary day feel more connected."
                };
                break;

            default:
                messages = new String[] {
                    "Today is a good day to try something new.",
                    "A small piece of good news may be coming your way.",
                    "Taking a short pause can help you see your next step more clearly."
                };
                break;
        }

        return messages[random.nextInt(messages.length)];
    }

    private String getRandomSmallStep(String category) {
        String[] steps;

        switch (category) {
            case "Study":
                steps = new String[] {
                    "Focus on one task for 25 minutes, then take a short break.",
                    "Write down one question you want to answer today.",
                    "Review one topic before moving on to the next."
                };
                break;

            case "Career":
                steps = new String[] {
                    "Spend 10 minutes updating one part of your resume or profile.",
                    "Reach out to someone whose work you find interesting.",
                    "Write down one goal and the next action you can take."
                };
                break;

            case "Relationships":
                steps = new String[] {
                    "Send a thoughtful message to someone you care about.",
                    "Ask someone how they are doing, then give them time to answer.",
                    "Make space for one conversation without multitasking."
                };
                break;

            default:
                steps = new String[] {
                    "Take a short walk or step away from your screen.",
                    "Finish one small task you have been putting off.",
                    "Make a little time for something you enjoy."
                };
                break;
        }

        return steps[random.nextInt(steps.length)];
    }

    private static class TarotCard {
        private final String name;
        private final String keyword;
        private final String symbol;
        private final Color accentColor;

        private TarotCard(
            String name,
            String keyword,
            String symbol,
            Color accentColor
        ) {
            this.name = name;
            this.keyword = keyword;
            this.symbol = symbol;
            this.accentColor = accentColor;
        }
    }

    private class TarotCardPanel extends JPanel {
        private boolean faceUp = false;
        private TarotCard currentCard;

        private TarotCardPanel() {
            setPreferredSize(new Dimension(340, 165));
            setOpaque(false);
        }

        private void showBack() {
            faceUp = false;
            currentCard = null;
            repaint();
        }

        private void showCard(TarotCard card) {
            faceUp = true;
            currentCard = card;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int cardWidth = 245;
            int cardHeight = 145;
            int x = (getWidth() - cardWidth) / 2;
            int y = (getHeight() - cardHeight) / 2;

            // Draw a soft shadow behind the card.
            g2.setColor(new Color(40, 30, 55, 28));
            g2.fillRoundRect(
                x + 4, y + 5, cardWidth, cardHeight, 18, 18
            );

            if (!faceUp || currentCard == null) {
                drawCardBack(g2, x, y, cardWidth, cardHeight);
            } else {
                drawCardFront(g2, x, y, cardWidth, cardHeight);
            }

            g2.dispose();
        }

        private void drawCardBack(
            Graphics2D g2,
            int x,
            int y,
            int cardWidth,
            int cardHeight
        ) {
            g2.setColor(new Color(79, 59, 111));
            g2.fillRoundRect(x, y, cardWidth, cardHeight, 18, 18);

            g2.setColor(new Color(226, 203, 151));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(
                x + 7, y + 7, cardWidth - 14, cardHeight - 14, 14, 14
            );

            g2.setFont(new Font("Serif", Font.PLAIN, 38));
            drawCenteredText(g2, "✦", y + 72);

            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            drawCenteredText(g2, "DAILY TAROT", y + 112);
        }

        private void drawCardFront(
            Graphics2D g2,
            int x,
            int y,
            int cardWidth,
            int cardHeight
        ) {
            g2.setColor(new Color(255, 252, 246));
            g2.fillRoundRect(x, y, cardWidth, cardHeight, 18, 18);

            g2.setColor(currentCard.accentColor);
            g2.setStroke(new BasicStroke(3));
            g2.drawRoundRect(
                x + 2, y + 2, cardWidth - 4, cardHeight - 4, 18, 18
            );

            g2.setColor(new Color(65, 53, 76));
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            drawCenteredText(g2, currentCard.name, y + 31);

            g2.setColor(currentCard.accentColor);
            g2.setFont(new Font("Serif", Font.PLAIN, 42));
            drawCenteredText(g2, currentCard.symbol, y + 83);

            g2.setColor(new Color(105, 96, 116));
            g2.setFont(new Font("SansSerif", Font.PLAIN, 13));
            drawCenteredText(g2, currentCard.keyword, y + 122);
        }

        private void drawCenteredText(
            Graphics2D g2,
            String text,
            int baselineY
        ) {
            FontMetrics metrics = g2.getFontMetrics();
            int textX = (getWidth() - metrics.stringWidth(text)) / 2;
            g2.drawString(text, textX, baselineY);
        }
    }
}