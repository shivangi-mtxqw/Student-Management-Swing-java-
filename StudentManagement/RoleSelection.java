import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RoleSelection extends JFrame implements ActionListener {

    JButton managerBtn, studentBtn, teacherBtn, otherBtn;

    RoleSelection() {

        setTitle("College Portal");
        setSize(600,500);
        setLayout(null);
        getContentPane().setBackground(Color.BLACK);

        JLabel title = new JLabel("Please choose any one For Login");
        title.setBounds(120,20,400,30);
        title.setForeground(Color.YELLOW);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        managerBtn = createBtn("Are You Manager");
        studentBtn = createBtn("Are You Student");
        teacherBtn = createBtn("Are You Teacher");
        otherBtn = createBtn("Other Peoples");

        managerBtn.setBounds(150,80,300,50);
        studentBtn.setBounds(150,150,300,50);
        teacherBtn.setBounds(150,220,300,50);
        otherBtn.setBounds(150,290,300,50);

        add(managerBtn);
        add(studentBtn);
        add(teacherBtn);
        add(otherBtn);

        managerBtn.addActionListener(this);
        studentBtn.addActionListener(this);
        teacherBtn.addActionListener(this);
        otherBtn.addActionListener(this);

        setVisible(true);
    }

    JButton createBtn(String text) {
        JButton b = new JButton(text);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.CYAN);
        b.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        return b;
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == managerBtn) {
            new ManagerPage();
        }
        else if(e.getSource() == studentBtn) {
            new StudentPage();
        }
        else if(e.getSource() == teacherBtn) {
            new TeacherPage();
        }
        else {
            JOptionPane.showMessageDialog(this,"Limited Access");
        }
    }
}