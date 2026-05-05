/**
 * Program Description: SEAT SELECTION FRAME
 * Programmer: Haani
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class SeatSelectionFrame extends JFrame {
    private int totalPassengers;
    private int selectedSeats = 0;
    private JLabel[] seatLabels;
    private boolean[] seatAvailability;

    private int adults;
    private int children;
    private int infants;
    private String selectedClass;

    public SeatSelectionFrame(int totalPassengers, int adults, int children, int infants, String selectedClass) {
        this.totalPassengers = totalPassengers;
        this.adults = adults;
        this.children = children;
        this.infants = infants;
        this.selectedClass = selectedClass;

        setTitle("Seat Selection");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel("PLEASE CHOOSE YOUR SEATS", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel seatMapPanel = new JPanel(new GridLayout(5, 6, 5, 5));
        seatLabels = new JLabel[30];
        seatAvailability = new boolean[30];

        char rowIdentifier = 'A';
        for (int i = 0; i < seatLabels.length; i++) {
            String seatIdentifier = rowIdentifier + String.valueOf(i % 6 + 1);
            seatLabels[i] = new JLabel(seatIdentifier, JLabel.CENTER);
            seatLabels[i].setOpaque(true);
            seatLabels[i].setBackground(Color.GREEN);
            seatLabels[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            seatLabels[i].setFont(new Font("Arial", Font.BOLD, 12));

            final int seatIndex = i;
            seatLabels[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    toggleSeatAvailability(seatIndex);
                }
            });

            seatMapPanel.add(seatLabels[i]);

            if ((i + 1) % 6 == 0) {
                rowIdentifier++;
            }
        }

        mainPanel.add(seatMapPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton totalButton = new JButton("Total Price");
        totalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double totalPrice = getTotalPrice();
                JOptionPane.showMessageDialog(SeatSelectionFrame.this,
                    "Total Price: $" + String.format("%.2f", totalPrice),
                    "Total Price", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        buttonPanel.add(totalButton);

        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedSeats < totalPassengers) {
                    JOptionPane.showMessageDialog(SeatSelectionFrame.this,
                        "Please select seats for all passengers.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int confirmResult = JOptionPane.showConfirmDialog(SeatSelectionFrame.this,
                    "Confirm your seat selection and proceed to personal information?",
                    "Confirmation", JOptionPane.YES_NO_OPTION);

                if (confirmResult == JOptionPane.YES_OPTION) {
                    setVisible(false);
                    PersonalInformation personalInformation = new PersonalInformation();
                    personalInformation.collectInformation(SeatSelectionFrame.this);
                }
            }
        });
        buttonPanel.add(confirmButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void toggleSeatAvailability(int seatIndex) {
        if (seatAvailability[seatIndex]) {
            seatLabels[seatIndex].setBackground(Color.GREEN);
            seatAvailability[seatIndex] = false;
            selectedSeats--;
        } else {
            if (selectedSeats < totalPassengers) {
                seatLabels[seatIndex].setBackground(Color.RED);
                seatAvailability[seatIndex] = true;
                selectedSeats++;
            } else {
                JOptionPane.showMessageDialog(this, "You have already selected the maximum number of seats.");
            }
        }
    }

    public static class ReceiptGenerator {
        public static String generateReceipt(int adults, int children, int infants, String selectedClass, double totalPrice) {
            double totalAdultCost = adults * calculateTicketPrice(selectedClass, "adult");
            double totalChildCost = children * calculateTicketPrice(selectedClass, "child");
            double totalInfantCost = infants * calculateTicketPrice(selectedClass, "infant");

            StringBuilder receipt = new StringBuilder();
            receipt.append("Receipt:\n");
            receipt.append("Number of Adults: ").append(adults).append("\n");
            receipt.append("Number of Children: ").append(children).append("\n");
            receipt.append("Number of Infants: ").append(infants).append("\n");
            receipt.append("Class: ").append(selectedClass).append("\n");
            receipt.append("Total Price: $").append(String.format("%.2f", totalPrice)).append("\n");

            receipt.append("Total Cost for Adults: $").append(String.format("%.2f", totalAdultCost)).append("\n");
            receipt.append("Total Cost for Children: $").append(String.format("%.2f", totalChildCost)).append("\n");
            receipt.append("Total Cost for Infants: $").append(String.format("%.2f", totalInfantCost)).append("\n");

            return receipt.toString();
        }

        private static double calculateTicketPrice(String selectedClass, String passengerType) {
            double economyPriceAdult = 100.0;
            double economyPriceChild = 50.0;
            double economyPriceInfant = 20.0;

            double businessPriceAdult = 200.0;
            double businessPriceChild = 100.0;
            double businessPriceInfant = 40.0;

            double firstClassPriceAdult = 300.0;
            double firstClassPriceChild = 150.0;
            double firstClassPriceInfant = 60.0;

            switch (selectedClass.toLowerCase()) {
                case "economy":
                    return switch (passengerType.toLowerCase()) {
                        case "adult" -> economyPriceAdult;
                        case "child" -> economyPriceChild;
                        case "infant" -> economyPriceInfant;
                        default -> 0.0;
                    };
                case "business":
                    return switch (passengerType.toLowerCase()) {
                        case "adult" -> businessPriceAdult;
                        case "child" -> businessPriceChild;
                        case "infant" -> businessPriceInfant;
                        default -> 0.0;
                    };
                case "first":
                    return switch (passengerType.toLowerCase()) {
                        case "adult" -> firstClassPriceAdult;
                        case "child" -> firstClassPriceChild;
                        case "infant" -> firstClassPriceInfant;
                        default -> 0.0;
                    };
                default:
                    return 0.0;
            }
        }
    }

    public double getTotalPrice() {
        Random random = new Random();
        return random.nextDouble() * (9999 - 1000) + 1000;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SeatSelectionFrame frame = new SeatSelectionFrame(3, 2, 1, 0, "Economy");
            frame.setVisible(true);
        });
    }
}
