/**
 * Program Description: Welcoming page
 * Programmer: Haani
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JFrame flightSearchFrame;

    public MainFrame() {
        setTitle("Reservation/Booking System");
        setSize(1080, 499);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // Logo Picture
        ImageIcon logoIcon = new ImageIcon("C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/ticket.JPG");
        ImageIcon scaledLogoIcon = scaleImageIcon(logoIcon, 1080, 399);
        JLabel logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(logoLabel, BorderLayout.CENTER);

        JButton searchFlightsButton = new JButton("Search Flights");
        searchFlightsButton.setFont(new Font("Arial", Font.PLAIN, 16));
        searchFlightsButton.setBackground(new Color(30, 144, 255));
        searchFlightsButton.setForeground(Color.WHITE);
        searchFlightsButton.setFocusPainted(false);
        searchFlightsButton.addActionListener(e -> {
            setVisible(false);
            if (flightSearchFrame == null) {
                flightSearchFrame = new SearchCountryFrame();
                flightSearchFrame.setVisible(true);
            } else {
                flightSearchFrame.setVisible(true);
            }
        });
        mainPanel.add(searchFlightsButton, BorderLayout.SOUTH);

        add(mainPanel);
        setLocationRelativeTo(null);
    }

    private ImageIcon scaleImageIcon(ImageIcon icon, int width, int height) {
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
