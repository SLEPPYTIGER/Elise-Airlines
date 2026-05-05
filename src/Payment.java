/**
 * Program Description: PAYMENT
 * Programmer: NABIHAH
 * Date: 19/04/2024
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Payment extends JFrame implements ActionListener {
    private JComboBox<String> comboBoxCardType, comboBoxMonth, comboBoxYear;
    private JTextField txtCardNumber, txtSecurityCode, txtCardholderName, txtEmail, txtCountryCode, txtPhoneNumber;

    private String cardType;
    private String cardNumber;
    private String expiryDate;
    private String securityCode;
    private String cardholderName;
    private String email;
    private String countryCode;
    private String phoneNumber;

    public Payment() {
        super("Payment");
        Container cont = getContentPane();
        cont.setLayout(new BorderLayout());

        comboBoxCardType = new JComboBox<>(new String[]{"Visa", "MasterCard"});
        comboBoxMonth = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        comboBoxYear = new JComboBox<>(new String[]{"2022", "2023", "2024", "2025", "2026"});

        txtCardNumber = new JTextField(20);
        txtSecurityCode = new JTextField(5);
        txtCardholderName = new JTextField(20);
        txtEmail = new JTextField(20);
        txtCountryCode = new JTextField(5);
        txtPhoneNumber = new JTextField(10);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 2));
        panel.add(new JLabel("Card Type"));
        panel.add(comboBoxCardType);
        panel.add(new JLabel("Card Number"));
        panel.add(txtCardNumber);
        panel.add(new JLabel("Expiry Date"));
        panel.add(comboBoxMonth);
        panel.add(new JLabel(""));
        panel.add(comboBoxYear);
        panel.add(new JLabel("Security Code"));
        panel.add(txtSecurityCode);
        panel.add(new JLabel("Contact Information"));
        panel.add(new JLabel(""));
        panel.add(new JLabel("Cardholder's Name"));
        panel.add(txtCardholderName);
        panel.add(new JLabel("Email"));
        panel.add(txtEmail);
        panel.add(new JLabel("Country Code"));
        panel.add(txtCountryCode);
        panel.add(new JLabel("Phone Number"));
        panel.add(txtPhoneNumber);

        JPanel pnlSkip = new JPanel();
        pnlSkip.setLayout(new FlowLayout(FlowLayout.CENTER));
        JButton skipDetails = new JButton("OK");
        skipDetails.addActionListener(this);
        pnlSkip.add(skipDetails);

        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(pnlSkip, BorderLayout.SOUTH);

        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("OK")) {
            cardType = (String) comboBoxCardType.getSelectedItem();
            cardNumber = txtCardNumber.getText();
            expiryDate = comboBoxMonth.getSelectedItem() + " " + comboBoxYear.getSelectedItem();
            securityCode = txtSecurityCode.getText();
            cardholderName = txtCardholderName.getText();
            email = txtEmail.getText();
            countryCode = txtCountryCode.getText();
            phoneNumber = txtPhoneNumber.getText();

            displayTicket();
        }
    }

    private void displayTicket() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Receipt:\n");
        receipt.append("Card Type: ").append(cardType).append("\n");
        receipt.append("Card Number: ").append(cardNumber).append("\n");
        receipt.append("Expiry Date: ").append(expiryDate).append("\n");
        receipt.append("Security Code: ").append(securityCode).append("\n");
        receipt.append("Cardholder's Name: ").append(cardholderName).append("\n");
        receipt.append("Email: ").append(email).append("\n");
        receipt.append("Country Code: ").append(countryCode).append("\n");
        receipt.append("Phone Number: ").append(phoneNumber).append("\n");

        JOptionPane.showMessageDialog(this,
            receipt.toString(),
            "Payment Receipt", JOptionPane.INFORMATION_MESSAGE);
    }
}
