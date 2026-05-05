/**
 * Program Description: COUNTRY SEARCH FRAME
 * Programmer: Haani
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchCountryFrame extends JFrame {

    public SearchCountryFrame() {
        setTitle("Search for Country");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridLayout(0, 1, 0, 9));

        JLabel headerLabel = new JLabel("CHOOSE YOUR DESTINATION", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(headerLabel);

        ImageIcon melbourneIcon = getBannerImage("Melbourne, Australia");
        ImageIcon kualaLumpurIcon = getBannerImage("Kuala Lumpur, Malaysia");
        ImageIcon amsterdamIcon = getBannerImage("Amsterdam, Netherlands");
        ImageIcon lasVegasIcon = getBannerImage("Las Vegas, USA");
        ImageIcon londonIcon = getBannerImage("London, England");

        int iconWidth = getWidth();
        int iconHeight = getHeight() / 9;
        Image melbourneImage = melbourneIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image kualaLumpurImage = kualaLumpurIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image amsterdamImage = amsterdamIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image lasVegasImage = lasVegasIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image londonImage = londonIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);

        ImageIcon melbourneResizedIcon = new ImageIcon(melbourneImage);
        ImageIcon kualaLumpurResizedIcon = new ImageIcon(kualaLumpurImage);
        ImageIcon amsterdamResizedIcon = new ImageIcon(amsterdamImage);
        ImageIcon lasVegasResizedIcon = new ImageIcon(lasVegasImage);
        ImageIcon londonResizedIcon = new ImageIcon(londonImage);

        JPanel melbournePanel = createCountryPanel(melbourneResizedIcon, "Melbourne, Australia");
        JPanel kualaLumpurPanel = createCountryPanel(kualaLumpurResizedIcon, "Kuala Lumpur, Malaysia");
        JPanel amsterdamPanel = createCountryPanel(amsterdamResizedIcon, "Amsterdam, Netherlands");
        JPanel lasVegasPanel = createCountryPanel(lasVegasResizedIcon, "Las Vegas, USA");
        JPanel londonPanel = createCountryPanel(londonResizedIcon, "London, England");

        mainPanel.add(melbournePanel);
        mainPanel.add(kualaLumpurPanel);
        mainPanel.add(amsterdamPanel);
        mainPanel.add(lasVegasPanel);
        mainPanel.add(londonPanel);

        add(mainPanel);
    }

    private ImageIcon getBannerImage(String country) {
        String imagePath;
        switch (country) {
            case "Melbourne, Australia":
                imagePath = "C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/SEARCH FLIGHTS FRAME/AUSTRALIA.jpg";
                break;
            case "Kuala Lumpur, Malaysia":
                imagePath = "C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/SEARCH FLIGHTS FRAME/KUALA LUMPUR.jpg";
                break;
            case "Amsterdam, Netherlands":
                imagePath = "C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/SEARCH FLIGHTS FRAME/AMSTERDAM.jpg";
                break;
            case "Las Vegas, USA":
                imagePath = "C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/SEARCH FLIGHTS FRAME/AMERIKA.jpg";
                break;
            case "London, England":
                imagePath = "C:/Users/User/Desktop/UPTM/UPTM COURSE/NOTES SEM 2/OBJECT ORIENTED PROGRAMMING/JAVA BLUE J/EliseAirline/image/SEARCH FLIGHTS FRAME/LONDON.jpg";
                break;
            default:
                imagePath = "path/to/default/banner.jpg";
        }

        ImageIcon originalIcon = new ImageIcon(imagePath);
        int maxWidth = 800;
        int maxHeight = 600;
        int originalWidth = originalIcon.getIconWidth();
        int originalHeight = originalIcon.getIconHeight();
        int scaledWidth, scaledHeight;
        double widthRatio = (double) maxWidth / originalWidth;
        double heightRatio = (double) maxHeight / originalHeight;

        double scaleFactor = Math.min(widthRatio, heightRatio);
        scaledWidth = (int) (originalWidth * scaleFactor);
        scaledHeight = (int) (originalHeight * scaleFactor);

        Image scaledImage = originalIcon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    private JPanel createCountryPanel(ImageIcon icon, String countryName) {
        JPanel panel = new JPanel(new BorderLayout());
        JButton button = new JButton(icon);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new SearchFlightsFrame(countryName).setVisible(true);
            }
        });
        panel.add(button, BorderLayout.CENTER);
        JLabel label = new JLabel(countryName, JLabel.CENTER);
        panel.add(label, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SearchCountryFrame frame = new SearchCountryFrame();
            frame.setVisible(true);
        });
    }
}
