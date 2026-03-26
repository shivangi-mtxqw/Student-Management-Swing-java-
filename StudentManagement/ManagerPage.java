import javax.swing.*;
import java.awt.event.*;

public class ManagerPage extends JFrame implements ActionListener {

    JButton addFee, editFee, viewFee, exit;

    ManagerPage() {

        setTitle("Manager Panel");
        setSize(400,350);
        setLayout(null);

        // Buttons
        addFee = new JButton("Add Fee Structure");
        editFee = new JButton("Edit/Delete Fee");
        viewFee = new JButton("View Fee Structure");
        exit = new JButton("Exit");

        // Set positions
        addFee.setBounds(100,40,200,40);
        editFee.setBounds(100,100,200,40);
        viewFee.setBounds(100,160,200,40);
        exit.setBounds(100,220,200,40);

        // Add buttons to frame
        add(addFee);
        add(editFee);
        add(viewFee);
        add(exit);

        // Add actions
        addFee.addActionListener(this);
        editFee.addActionListener(this);
        viewFee.addActionListener(this);
        exit.addActionListener(this);

        setVisible(true);
    }

    // ---------------- ACTION ----------------
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addFee) {
            new AddFeePage();
        }
        else if(e.getSource() == editFee) {
            new EditFeePage();   // IMPORTANT
        }
        else if(e.getSource() == viewFee) {
            new FeeStructure();
        }
        else if(e.getSource() == exit) {
            System.exit(0);
        }
    }
}