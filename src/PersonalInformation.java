/**
 * Program Description: PERSONAL INFORMATION
 * Programmer: SIMON
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PersonalInformation {
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String confirmEmail;
    private String countryName;
    private String phoneNumber;

    public void collectInformation(JFrame frame) {
        JPanel panel = new JPanel(new GridLayout(8, 2));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel firstNameLabel = new JLabel("First Name:");
        JTextField firstNameField = new JTextField(20);
        panel.add(firstNameLabel);
        panel.add(firstNameField);

        JLabel middleNameLabel = new JLabel("Middle Name:");
        JTextField middleNameField = new JTextField(20);
        panel.add(middleNameLabel);
        panel.add(middleNameField);

        JLabel lastNameLabel = new JLabel("Last Name:");
        JTextField lastNameField = new JTextField(20);
        panel.add(lastNameLabel);
        panel.add(lastNameField);

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(20);
        panel.add(emailLabel);
        panel.add(emailField);

        JLabel confirmEmailLabel = new JLabel("Confirm Email:");
        JTextField confirmEmailField = new JTextField(20);
        panel.add(confirmEmailLabel);
        panel.add(confirmEmailField);

        JLabel countryLabel = new JLabel("Country Name:");
        JTextField countryField = new JTextField(20);
        panel.add(countryLabel);
        panel.add(countryField);

        JLabel phoneLabel = new JLabel("Phone Number:");
        JTextField phoneField = new JTextField(20);
        panel.add(phoneLabel);
        panel.add(phoneField);

        JButton flightsFoodButton = new JButton("Flights Food");
        flightsFoodButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                MenuFrame menuFrame = new MenuFrame();
                menuFrame.setVisible(true);
            }
        });
        panel.add(flightsFoodButton);

        JButton flightsLoungeButton = new JButton("Flights Lounge");
        flightsLoungeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                AirportLounge airportLounge = new AirportLounge();
                airportLounge.setVisible(true);
            }
        });
        panel.add(flightsLoungeButton);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Personal Information", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            firstName = firstNameField.getText();
            middleName = middleNameField.getText();
            lastName = lastNameField.getText();
            email = emailField.getText();
            confirmEmail = confirmEmailField.getText();
            countryName = countryField.getText();
            phoneNumber = phoneField.getText();

            int confirmResult = JOptionPane.showConfirmDialog(frame,
                "Confirm your personal information and proceed to payment?",
                "Confirmation", JOptionPane.YES_NO_OPTION);

            if (confirmResult == JOptionPane.YES_OPTION) {
                String receipt = generateReceipt();
                JOptionPane.showMessageDialog(frame, receipt, "Receipt", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private String generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Receipt:\n");
        receipt.append("First Name: ").append(firstName).append("\n");
        receipt.append("Middle Name: ").append(middleName).append("\n");
        receipt.append("Last Name: ").append(lastName).append("\n");
        receipt.append("Email: ").append(email).append("\n");
        receipt.append("Country Name: ").append(countryName).append("\n");
        receipt.append("Phone Number: ").append(phoneNumber).append("\n");
        return receipt.toString();
    }

    public static void main(String[] args) {
        PersonalInformation personalInformation = new PersonalInformation();
        JFrame frame = new JFrame();
        frame.setTitle("ELISE AIRLINES");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        personalInformation.collectInformation(frame);
    }
}
