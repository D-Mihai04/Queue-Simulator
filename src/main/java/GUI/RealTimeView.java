package GUI;

import javax.swing.*;

public class RealTimeView extends JFrame {

    private final JTextArea textArea;

    public RealTimeView() {
        setTitle("Real Time View");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        setVisible(true);
    }

    public void updateText(String text) {
        textArea.append(text + "\n");
    }
}
