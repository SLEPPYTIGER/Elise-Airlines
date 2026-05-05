import javax.swing.*;
import java.awt.*;

public class AirportLounge extends JFrame {
    public AirportLounge() {
        super("Airport Lounge");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Airport Lounge (placeholder screen)", JLabel.CENTER), BorderLayout.CENTER);

        JButton proceed = new JButton("Proceed to Payment");
        proceed.addActionListener(e -> {
            setVisible(false);
            Payment payment = new Payment();
            payment.setVisible(true);
        });

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.add(proceed);
        panel.add(footer, BorderLayout.SOUTH);

        setContentPane(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AirportLounge().setVisible(true));
    }
}
