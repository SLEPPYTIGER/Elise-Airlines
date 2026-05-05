/**
 * Program Description: SEARCH FLIGHTS FRAME
 * Programmer: Haani
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchFlightsFrame extends JFrame {
    private String selectedCountry;
    private JComboBox<String> comboBoxMonth;
    private JComboBox<String> comboBoxYear;
    private JComboBox<String> comboBoxDay;
    private JComboBox<String> comboBoxTime;
    private JComboBox<Integer> adultComboBox;
    private JComboBox<Integer> childComboBox;
    private JComboBox<Integer> infantComboBox;
    private JLabel bannerLabel;

    public SearchFlightsFrame(String selectedCountry) {
        this.selectedCountry = selectedCountry;
        setTitle("Search for Flights");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        ImageIcon bannerImage = getBannerImage(selectedCountry);
        if (bannerImage != null) {
            bannerLabel = new JLabel(bannerImage);
            bannerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(bannerLabel);
        }

        JLabel titleLabel = new JLabel("CLARIFICATION AVAILABILITY FLIGHT", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(titleLabel);

        JLabel countryLabel = new JLabel("Selected Country: " + selectedCountry);
        countryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(countryLabel);

        JPanel comboBoxPanel = new JPanel();
        comboBoxMonth = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        comboBoxYear = new JComboBox<>(new String[]{"2022", "2023", "2024", "2025", "2026"});
        comboBoxDay = new JComboBox<>(new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"});
        comboBoxTime = new JComboBox<>(new String[]{"Morning", "Afternoon", "Evening"});
        comboBoxPanel.add(comboBoxMonth);
        comboBoxPanel.add(comboBoxDay);
        comboBoxPanel.add(comboBoxYear);
        comboBoxPanel.add(comboBoxTime);
        comboBoxPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(comboBoxPanel);

        JPanel classPassengersPanel = new JPanel();
        classPassengersPanel.setLayout(new BoxLayout(classPassengersPanel, BoxLayout.Y_AXIS));

        JPanel classPanel = new JPanel();
        JLabel classLabel = new JLabel("Select Class:");
        JComboBox<String> classComboBox = new JComboBox<>(new String[]{"Economy", "Business", "First"});
        classPanel.add(classLabel);
        classPanel.add(classComboBox);
        classPassengersPanel.add(classPanel);

        JPanel passengersPanel = new JPanel();
        passengersPanel.setLayout(new FlowLayout());

        JLabel adultLabel = new JLabel("Adults:");
        adultComboBox = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4, 5});

        JLabel childLabel = new JLabel("Children:");
        childComboBox = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4, 5});

        JLabel infantLabel = new JLabel("Infants:");
        infantComboBox = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4, 5});

        passengersPanel.add(adultLabel);
        passengersPanel.add(adultComboBox);
        passengersPanel.add(childLabel);
        passengersPanel.add(childComboBox);
        passengersPanel.add(infantLabel);
        passengersPanel.add(infantComboBox);
        classPassengersPanel.add(passengersPanel);

        mainPanel.add(classPassengersPanel);

        JButton searchButton = new JButton("Search Flights");
        searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchButton.setBackground(new Color(30, 144, 255));
        searchButton.setForeground(Color.WHITE);
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int adults = (int) adultComboBox.getSelectedItem();
                int children = (int) childComboBox.getSelectedItem();
                int infants = (int) infantComboBox.getSelectedItem();

                if (adults == 0 && children == 0 && infants == 0) {
                    JOptionPane.showMessageDialog(SearchFlightsFrame.this,
                        "Please select at least one passenger.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (infants > 0 && adults == 0) {
                    JOptionPane.showMessageDialog(SearchFlightsFrame.this,
                        "You must select at least one adult when booking with infants.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String selectedClass = (String) classComboBox.getSelectedItem();

                SeatSelectionFrame seatSelectionFrame = new SeatSelectionFrame(adults + children + infants, adults, children, infants, selectedClass);
                seatSelectionFrame.setVisible(true);
                seatSelectionFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                        double totalPrice = seatSelectionFrame.getTotalPrice();
                        String receipt = generateReceipt(adults, children, infants, selectedClass, totalPrice);
                        JOptionPane.showMessageDialog(SearchFlightsFrame.this, receipt, "Receipt", JOptionPane.INFORMATION_MESSAGE);
                    }
                });
            }
        });
        mainPanel.add(searchButton);

        mainPanel.add(Box.createVerticalGlue());

        add(mainPanel);
    }

    private String generateReceipt(int adults, int children, int infants, String selectedClass, double totalPrice) {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Receipt:\n");
        receipt.append("Number of Adults: ").append(adults).append("\n");
        receipt.append("Number of Children: ").append(children).append("\n");
        receipt.append("Number of Infants: ").append(infants).append("\n");
        receipt.append("Class: ").append(selectedClass).append("\n");
        receipt.append("Total Price: $").append(String.format("%.2f", totalPrice));
        return receipt.toString();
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

        try {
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
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SearchFlightsFrame frame = new SearchFlightsFrame("Selected Country");
            frame.setVisible(true);
        });
    }
}
