/**
 * Program Description: MENU
 * Programmer: IRDINA
 * Date: 19/04/2024
 */
import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class MenuFrame extends JFrame implements ActionListener {
    private JLabel menuList1, menuList2, menuList3, menuList4, menuList5;
    private JList<String> ldList, hmList, icList, pmList, bList;
    private JButton skipLounge, skipDetails;
    private JComboBox<Integer> ldCount, hmCount, icCount, pmCount, bCount;

    private Map<String, JList<String>> menuLists;
    private Map<String, JComboBox<Integer>> countComboBoxes;

    public MenuFrame() {
        super("ELISE AIRLINES");
        Container cont = getContentPane();
        cont.setLayout(new BorderLayout());

        menuList1 = new JLabel("Local Delights");
        menuList2 = new JLabel("Healthy Meals");
        menuList3 = new JLabel("International Cuisine");
        menuList4 = new JLabel("Premium Meals");
        menuList5 = new JLabel("Beverages");

        ldList = new JList<>(new String[]{"Nasi Lemak (MYR10)", "Chicken Rice (MYR9)", "Pad Thai (MYR8)"});
        hmList = new JList<>(new String[]{"Salads (MYR9)", "Grilled Chicken (MYR13)", "Fresh Fruit Platters (MYR15)"});
        icList = new JList<>(new String[]{"Pasta (MYR20)", "Sushi (MYR25)", "Curry (MYR10)"});
        pmList = new JList<>(new String[]{"Steak (MYR45)", "Seafood (MYR40)", "Champagne (MYR55)"});
        bList = new JList<>(new String[]{"Soft Drinks (MYR5)", "Water (MYR3)", "Juice (MYR8)"});

        skipLounge = new JButton("AIRPORT LOUNGE");
        skipDetails = new JButton("OK");

        Integer[] counts = {0, 1, 2, 3, 4, 5};
        ldCount = new JComboBox<>(counts);
        hmCount = new JComboBox<>(counts);
        icCount = new JComboBox<>(counts);
        pmCount = new JComboBox<>(counts);
        bCount = new JComboBox<>(counts);

        menuLists = new HashMap<>();
        countComboBoxes = new HashMap<>();
        menuLists.put("Local Delights", ldList);
        menuLists.put("Healthy Meals", hmList);
        menuLists.put("International Cuisine", icList);
        menuLists.put("Premium Meals", pmList);
        menuLists.put("Beverages", bList);
        countComboBoxes.put("Local Delights", ldCount);
        countComboBoxes.put("Healthy Meals", hmCount);
        countComboBoxes.put("International Cuisine", icCount);
        countComboBoxes.put("Premium Meals", pmCount);
        countComboBoxes.put("Beverages", bCount);

        JPanel pnlMenu = new JPanel(new GridLayout(5, 3));
        pnlMenu.setBorder(new TitledBorder(new EtchedBorder(), "Menu (Optional)"));

        pnlMenu.add(menuList1);
        pnlMenu.add(new JScrollPane(ldList));
        pnlMenu.add(ldCount);
        pnlMenu.add(menuList2);
        pnlMenu.add(new JScrollPane(hmList));
        pnlMenu.add(hmCount);
        pnlMenu.add(menuList3);
        pnlMenu.add(new JScrollPane(icList));
        pnlMenu.add(icCount);
        pnlMenu.add(menuList4);
        pnlMenu.add(new JScrollPane(pmList));
        pnlMenu.add(pmCount);
        pnlMenu.add(menuList5);
        pnlMenu.add(new JScrollPane(bList));
        pnlMenu.add(bCount);

        JPanel pnlSkip = new JPanel(new GridLayout(1, 2));
        pnlSkip.setBorder(new TitledBorder(new EtchedBorder(), "Skip to: "));
        pnlSkip.add(skipLounge);
        pnlSkip.add(skipDetails);

        cont.add(pnlMenu, BorderLayout.CENTER);
        cont.add(pnlSkip, BorderLayout.SOUTH);

        skipLounge.addActionListener(this);
        skipDetails.addActionListener(this);

        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MenuFrame frame = new MenuFrame();
                frame.setVisible(true);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == skipLounge) {
            this.setVisible(false);
            AirportLounge airportLounge = new AirportLounge();
            airportLounge.setVisible(true);
        } else if (e.getSource() == skipDetails) {
            for (JList<String> list : menuLists.values()) {
                list.clearSelection();
            }

            for (JComboBox<Integer> comboBox : countComboBoxes.values()) {
                comboBox.setSelectedIndex(0);
            }

            this.setVisible(false);
            Payment paymentFrame = new Payment();
            paymentFrame.setVisible(true);
        }
    }

    public Map<String, Integer> getSelectedMenuItems() {
        Map<String, Integer> selectedItems = new HashMap<>();
        for (String category : menuLists.keySet()) {
            JList<String> list = menuLists.get(category);
            JComboBox<Integer> comboBox = countComboBoxes.get(category);
            int selectedIndex = list.getSelectedIndex();
            int count = (Integer) comboBox.getSelectedItem();
            if (selectedIndex != -1 && count > 0) {
                String selectedItem = list.getModel().getElementAt(selectedIndex);
                selectedItems.put(selectedItem, count);
            }
        }
        return selectedItems;
    }
}
