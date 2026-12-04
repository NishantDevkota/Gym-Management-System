import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class GymGUI extends JFrame {
    private JTextField idField, nameField, locationField, phoneField, emailField,
            genderField, dobField, startDateField, trainerField, dueField;
    private JTextArea displayArea;
    private ArrayList<GymMember> memberList = new ArrayList<>();

    public GymGUI() {
        setTitle("Gym Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panels
        JPanel input = new JPanel(new GridLayout(11, 2));
        JPanel buttons = new JPanel(new GridLayout(3, 5));

        // Fields
        idField = new JTextField(); nameField = new JTextField(); locationField = new JTextField();
        phoneField = new JTextField(); emailField = new JTextField(); genderField = new JTextField();
        dobField = new JTextField(); startDateField = new JTextField();
        trainerField = new JTextField(); dueField = new JTextField();

        // Input Labels & Fields
        input.add(new JLabel("ID:")); input.add(idField);
        input.add(new JLabel("Name:")); input.add(nameField);
        input.add(new JLabel("Location:")); input.add(locationField);
        input.add(new JLabel("Phone:")); input.add(phoneField);
        input.add(new JLabel("Email:")); input.add(emailField);
        input.add(new JLabel("Gender:")); input.add(genderField);
        input.add(new JLabel("DOB:")); input.add(dobField);
        input.add(new JLabel("Start Date:")); input.add(startDateField);
        input.add(new JLabel("Trainer Name (Premium):")); input.add(trainerField);
        input.add(new JLabel("Amount (For Due):")); input.add(dueField);

        // Display Area
        displayArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Button Setup
        String[] btnLabels = {
            "Add Regular", "Add Premium", "Activate", "Deactivate", "Mark Attendance",
            "Upgrade", "Calculate Discount", "Revert to Regular", "Remove Regular",
            "Pay Dues", "Display", "Clear", "Save to File", "Read from File"
        };

        for (String label : btnLabels) {
            JButton btn = new JButton(label);
            btn.addActionListener(e -> handleAction(label));
            buttons.add(btn);
        }

        // Background Colors
        Color bgColor = new Color(230, 245, 255); // Light blue
        getContentPane().setBackground(bgColor);
        input.setBackground(bgColor);
        buttons.setBackground(new Color(210, 230, 250));
        displayArea.setBackground(Color.WHITE);

        for (Component c : input.getComponents()) {
            if (c instanceof JTextField) {
                c.setBackground(Color.WHITE);
            }
        }

        // Add components to layout
        add(input, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void handleAction(String action) {
        String id = idField.getText().trim();
        GymMember found = findById(id);

        try {
            switch (action) {
                case "Add Regular":
                    if (found != null) {
                        JOptionPane.showMessageDialog(this, "Duplicate Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    GymMember rm = new RegularMember(id, nameField.getText(), locationField.getText(),
                            phoneField.getText(), emailField.getText(), genderField.getText(),
                            dobField.getText(), startDateField.getText());
                    memberList.add(rm);
                    JOptionPane.showMessageDialog(this, "Regular member added successfully.");
                    break;

                case "Add Premium":
                    if (found != null) {
                        JOptionPane.showMessageDialog(this, "Duplicate Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    GymMember pm = new PremiumMember(id, nameField.getText(), locationField.getText(),
                            phoneField.getText(), emailField.getText(), genderField.getText(),
                            dobField.getText(), startDateField.getText(), trainerField.getText());
                    memberList.add(pm);
                    JOptionPane.showMessageDialog(this, "Premium member added successfully.");
                    break;

                case "Activate":
                    if (found != null) { found.activate(); JOptionPane.showMessageDialog(this, "Membership activated."); }
                    else JOptionPane.showMessageDialog(this, "ID Not Found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Deactivate":
                    if (found != null) { found.deactivate(); JOptionPane.showMessageDialog(this, "Membership deactivated."); }
                    else JOptionPane.showMessageDialog(this, "ID Not Found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Mark Attendance":
                    if (found != null && found.isActive()) {
                        found.markAttendance();
                        JOptionPane.showMessageDialog(this, "Attendance marked.");
                    } else JOptionPane.showMessageDialog(this, "Member not active or not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Upgrade":
                    if (found instanceof RegularMember && found.isActive()) {
                        memberList.remove(found);
                        GymMember upgraded = new PremiumMember(id, found.name, found.location, found.phone,
                                found.email, found.gender, found.dob, found.startDate, trainerField.getText());
                        memberList.add(upgraded);
                        JOptionPane.showMessageDialog(this, "Upgraded to Premium.");
                    } else JOptionPane.showMessageDialog(this, "Upgrade failed. Check ID and status.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Calculate Discount":
                    if (found != null)
                        JOptionPane.showMessageDialog(this, "Discount: " + (found.getDiscount() * 100) + "%");
                    else JOptionPane.showMessageDialog(this, "Member not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Revert to Regular":
                    if (found instanceof PremiumMember) {
                        memberList.remove(found);
                        GymMember reverted = new RegularMember(id, found.name, found.location, found.phone,
                                found.email, found.gender, found.dob, found.startDate);
                        memberList.add(reverted);
                        JOptionPane.showMessageDialog(this, "Reverted to Regular.");
                    } else JOptionPane.showMessageDialog(this, "Not Premium or Not Found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Remove Regular":
                    if (found instanceof RegularMember) {
                        memberList.remove(found);
                        JOptionPane.showMessageDialog(this, "Regular member removed.");
                    } else JOptionPane.showMessageDialog(this, "Not Regular or Not Found.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Pay Dues":
                    if (found instanceof PremiumMember) {
                        try {
                            double amt = Double.parseDouble(dueField.getText().trim());
                            ((PremiumMember) found).payDue(amt);
                            JOptionPane.showMessageDialog(this, "Due of Rs. " + amt + " paid.");
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(this, "Invalid amount entered!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else JOptionPane.showMessageDialog(this, "Not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                    break;

                case "Display":
                    StringBuilder sb = new StringBuilder(String.format("%-5s %-15s %-15s %-15s %-25s %-10s %-10s %-10s %-5s %-10s %-10s %-15s %-15s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Start", "Plan", "Price", "Attn", "Active", "Due", "Discount", "Net"));
                    for (GymMember gm : memberList) sb.append(gm.displayDetails()).append("\n");
                    displayArea.setText(sb.toString());
                    break;

                case "Clear":
                    idField.setText(""); nameField.setText(""); locationField.setText(""); phoneField.setText("");
                    emailField.setText(""); genderField.setText(""); dobField.setText(""); startDateField.setText("");
                    trainerField.setText(""); dueField.setText(""); displayArea.setText("");
                    break;

                case "Save to File":
                    try (PrintWriter pw = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
                        for (GymMember gm : memberList) pw.println(gm.displayDetails());
                        JOptionPane.showMessageDialog(this, "Saved to MemberDetails.txt");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "File write error.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case "Read from File":
                    try (BufferedReader br = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                        displayArea.setText("");
                        String line;
                        while ((line = br.readLine()) != null) {
                            displayArea.append(line + "\n");
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "File not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private GymMember findById(String id) {
        for (GymMember gm : memberList) {
            if (gm.getId().equals(id)) return gm;
        }
        return null;
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}
