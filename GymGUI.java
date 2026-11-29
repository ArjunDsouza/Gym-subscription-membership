package BLUEJ;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;

public class GymGUI extends JFrame {
    private ArrayList<GymMember> members = new ArrayList<>();
    private ArrayList<Double> regularPrices = new ArrayList<>();
    private ArrayList<Double> premiumPrices = new ArrayList<>();
    private JTextField idField, nameField, locationField, phoneField, emailField, genderField, referralField, amountField, reasonField, trainerField;
    private JComboBox<String> dobDayBox, dobMonthBox, dobYearBox;
    private JComboBox<String> msDayBox, msMonthBox, msYearBox;
    private JTextField discountPercentField;
    private JComboBox<Double> regularPlanBox, premiumPlanBox;
    private JLabel discountedPremiumLabel, discountedRegularLabel;

    public GymGUI() {
        setTitle("Gym Membership System");
        setSize(1100, 750);
        setLayout(new GridLayout(25, 2, 5, 5));

        Font font = new Font("Arial", Font.PLAIN, 14);
        UIManager.put("Label.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextField.font", font);

        idField = addField("ID:");
        nameField = addField("Name:");
        locationField = addField("Location:");
        phoneField = addField("Phone:");
        emailField = addField("Email:");
        genderField = addField("Gender:");

        add(new JLabel("DOB (YYYY-MM-DD):"));
        dobDayBox = new JComboBox<>(createNumbers(1, 31));
        dobMonthBox = new JComboBox<>(createNumbers(1, 12));
        dobYearBox = new JComboBox<>(createNumbers(1950, 2025));
        add(buildComboPanel(dobDayBox, dobMonthBox, dobYearBox));

        add(new JLabel("Membership Start Date:"));
        msDayBox = new JComboBox<>(createNumbers(1, 31));
        msMonthBox = new JComboBox<>(createNumbers(1, 12));
        msYearBox = new JComboBox<>(createNumbers(1950, 2025));
        add(buildComboPanel(msDayBox, msMonthBox, msYearBox));

        referralField = addField("Referral Source:");
        amountField = addField("Paid Amount:");
        reasonField = addField("Removal Reason:");
        trainerField = addField("Trainer’s Name:");

        discountPercentField = addField("Discount (%):");
        JButton setDiscountBtn = new JButton("Calculate Discount"); 
        setDiscountBtn.addActionListener(e -> applyDiscount());
        add(setDiscountBtn);

        add(new JLabel("Regular Plan Options:"));
        regularPlanBox = new JComboBox<>();
        add(regularPlanBox);

        add(new JLabel("Premium Plan Options:"));
        premiumPlanBox = new JComboBox<>();
        add(premiumPlanBox);

        JButton addPlanBtn = new JButton("Add Price Plan");
        addPlanBtn.addActionListener(e -> addPricePlan());
        add(addPlanBtn);
        add(new JLabel("")); 

        discountedRegularLabel = new JLabel("Discounted Regular Plan: N/A");
        add(discountedRegularLabel);

        discountedPremiumLabel = new JLabel("Discounted Premium Plan: N/A");
        add(discountedPremiumLabel);

       
        addButton("Add Regular Member", e -> addMember(false));
        addButton("Add Premium Member", e -> addMember(true));
        addButton("Active MemberShip", e -> activateMember());
        addButton("Deactivate MemberShip", e -> deactivateMember());
        addButton("Mark Attendance", e -> markAttendance());
        addButton("Upgrade Plan", e -> upgradePlan());
        addButton("Calculate Discount", e -> applyDiscount());
        addButton("Revert Regular Member", e -> revertMember(false));
        addButton("Revert Premium Member", e -> revertMember(true));
        addButton("Pay Due Amount", e -> payDueAmount());
        addButton("Display", e -> displayMembers());
        addButton("Clear", e -> clearFields());
        addButton("Save to File", e -> saveToFile());
        addButton("Read From File", e -> readFromFile());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JTextField addField(String label) {
        JLabel lbl = new JLabel(label);
        JTextField field = new JTextField();
        add(lbl);
        add(field);
        return field;
    }

    private void addButton(String label, ActionListener action) {
        JButton button = new JButton(label);
        button.addActionListener(action);
        add(button);
    }

    private JPanel buildComboPanel(JComboBox<String> day, JComboBox<String> month, JComboBox<String> year) {
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(year);
        panel.add(month);
        panel.add(day);
        return panel;
    }

    private String[] createNumbers(int start, int end) {
        String[] nums = new String[end - start + 1];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = String.valueOf(start + i);
        }
        return nums;
    }

    private void addPricePlan() {
        String regular = JOptionPane.showInputDialog(this, "Enter Regular Plan Price:");
        String premium = JOptionPane.showInputDialog(this, "Enter Premium Plan Price:");
        try {
            double r = Double.parseDouble(regular);
            double p = Double.parseDouble(premium);
            regularPrices.add(r);
            premiumPrices.add(p);
            regularPlanBox.addItem(r);
            premiumPlanBox.addItem(p);
            JOptionPane.showMessageDialog(this, "Plans added.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price input.");
        }
    }

    private void applyDiscount() {
        try {
            double discount = Double.parseDouble(discountPercentField.getText().trim());
            double reg = (double) regularPlanBox.getSelectedItem();
            double prem = (double) premiumPlanBox.getSelectedItem();
            double regDiscounted = reg - (reg * discount / 100);
            double premDiscounted = prem - (prem * discount / 100);
            discountedRegularLabel.setText("Discounted Regular Plan: " + regDiscounted);
            discountedPremiumLabel.setText("Discounted Premium Plan: " + premDiscounted);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in applying discount.");
        }
    }

    private void addMember(boolean isPremium) {
        String id = idField.getText().trim();
        for (GymMember m : members) {
            if (m.getId().equals(id)) {
                JOptionPane.showMessageDialog(this, "Duplicate ID not allowed.");
                return;
            }
        }

        String name = nameField.getText().trim();
        String location = locationField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String gender = genderField.getText().trim();

        String dob = dobYearBox.getSelectedItem() + "-" + dobMonthBox.getSelectedItem() + "-" + dobDayBox.getSelectedItem();
        String msd = msYearBox.getSelectedItem() + "-" + msMonthBox.getSelectedItem() + "-" + msDayBox.getSelectedItem();

        double paidAmount = 0;
        try {
            paidAmount = Double.parseDouble(amountField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid paid amount.");
            return;
        }

        double discount = 0;
        try {
            discount = Double.parseDouble(discountPercentField.getText().trim());
        } catch (Exception e) {}

        if (isPremium) {
            double premiumPlan = (double) premiumPlanBox.getSelectedItem();
            double required = premiumPlan - (premiumPlan * discount / 100);
            if (paidAmount < required) {
                JOptionPane.showMessageDialog(this, "Insufficient amount for Premium Plan.");
                return;
            }
            String trainer = trainerField.getText().trim();
            String reason = reasonField.getText().trim();
            members.add(new PremiumMember(id, name, location, phone, email, gender, dob, msd, trainer, paidAmount, reason));
            JOptionPane.showMessageDialog(this, "Premium Member Added.");
        } else {
            double regularPlan = (double) regularPlanBox.getSelectedItem();
            double required = regularPlan - (regularPlan * discount / 100);
            if (paidAmount < required) {
                JOptionPane.showMessageDialog(this, "Insufficient amount for Regular Plan.");
                return;
            }
            String referral = referralField.getText().trim();
            members.add(new RegularMember(id, name, location, phone, email, gender, dob, msd, referral, paidAmount));
            JOptionPane.showMessageDialog(this, "Regular Member Added.");
        }
    }

    private void activateMember() {
        String id = idField.getText().trim();
        for (GymMember m : members) {
            if (m.getId().equals(id)) {
                m.activate();
                JOptionPane.showMessageDialog(this, "Member Activated.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Member not found.");
    }

    private void deactivateMember() {
        String id = idField.getText().trim();
        for (GymMember m : members) {
            if (m.getId().equals(id)) {
                m.deactivate();
                JOptionPane.showMessageDialog(this, "Member Deactivated.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Member not found.");
    }

    private void markAttendance() {
        String id = idField.getText().trim();
        for (GymMember m : members) {
            if (m.getId().equals(id) && m.isActive()) {
                m.markAttendance();
                JOptionPane.showMessageDialog(this, "Attendance marked.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Active member not found.");
    }

    private void revertMember(boolean isPremium) {
        String id = idField.getText().trim();
        for (GymMember m : members) {
            if (m.getId().equals(id) && (isPremium == (m instanceof PremiumMember))) {
                members.remove(m);
                JOptionPane.showMessageDialog(this, "Member Reverted.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Member not found.");
    }

    private void displayMembers() {
        JTextArea area = new JTextArea(20, 50);
        for (GymMember m : members) {
            area.append(m.toString() + "\n\n");
        }
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Members", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearFields() {
        for (Component c : getContentPane().getComponents()) {
            if (c instanceof JTextField tf) {
                tf.setText("");
            }
        }
    }

    private void upgradePlan() {
    String id = idField.getText().trim();
    for (int i = 0; i < members.size(); i++) {
        GymMember gm = members.get(i);
        if (gm instanceof RegularMember && gm.getId().equals(id)) {
            RegularMember reg = (RegularMember) gm;

            String trainer = trainerField.getText().trim();
            String removalReason = reasonField.getText().trim();

            // Create new PremiumMember using existing RegularMember info
            PremiumMember prem = new PremiumMember(
                reg.getId(),
                reg.getName(),
                reg.getLocation(),
                reg.getPhone(),
                reg.getEmail(),
                reg.getGender(),
                reg.getDob(),
                reg.getMembershipStartDate(),
                trainer,
                reg.getPaidAmount(),
                removalReason
            );

            // Replace RegularMember with PremiumMember
            members.set(i, prem);

            JOptionPane.showMessageDialog(this, "Member upgraded to Premium successfully!");
            return;
        }
    }

    JOptionPane.showMessageDialog(this, "Regular Member with given ID not found or already upgraded.");
}


    private void payDueAmount() {
        JOptionPane.showMessageDialog(this, "Pay Due Amount feature not yet implemented.");
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter("members.txt")) {
            for (GymMember m : members) {
                pw.println(m.toString()); 
            }
            JOptionPane.showMessageDialog(this, "Data saved to file.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to save file.");
        }
    }

    private void readFromFile() {
    members.clear(); // clear current list
    try (BufferedReader reader = new BufferedReader(new FileReader("members.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith("PremiumMember")) {
                // Lightweight parsing from .toString() format
                String[] data = line.split(",");
                String id = data[1].split("=")[1].trim();
                String name = data[2].split("=")[1].trim();
                String location = data[3].split("=")[1].trim();
                String phone = data[4].split("=")[1].trim();
                String email = data[5].split("=")[1].trim();
                String gender = data[6].split("=")[1].trim();
                String dob = data[7].split("=")[1].trim();
                String msd = data[8].split("=")[1].trim();
                String trainer = data[9].split("=")[1].trim();
                double paid = Double.parseDouble(data[10].split("=")[1].trim());
                String reason = data[11].split("=")[1].trim();

                members.add(new PremiumMember(id, name, location, phone, email, gender, dob, msd, trainer, paid, reason));
            } else if (line.startsWith("RegularMember")) {
                String[] data = line.split(",");
                String id = data[1].split("=")[1].trim();
                String name = data[2].split("=")[1].trim();
                String location = data[3].split("=")[1].trim();
                String phone = data[4].split("=")[1].trim();
                String email = data[5].split("=")[1].trim();
                String gender = data[6].split("=")[1].trim();
                String dob = data[7].split("=")[1].trim();
                String msd = data[8].split("=")[1].trim();
                String referral = data[9].split("=")[1].trim();
                double paid = Double.parseDouble(data[10].split("=")[1].trim());

                members.add(new RegularMember(id, name, location, phone, email, gender, dob, msd, referral, paid));
            }
        }
        JOptionPane.showMessageDialog(this, "Data loaded from file.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Failed to read file: " + e.getMessage());
    }
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GymGUI::new);
    }
}
