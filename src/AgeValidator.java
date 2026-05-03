import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AgeValidator extends JFrame {

    private JTextField ageField;
    private JTextField resultField;
    private JButton checkButton;

    public AgeValidator() {
        setTitle("Age Validator");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel ageLabel = new JLabel("Enter your age: ");
        ageField = new JTextField(10);
        checkButton = new JButton("Check");
        resultField = new JTextField(30);
        resultField.setEditable(false);

        add(ageLabel);
        add(ageField);
        add(checkButton);
        add(resultField);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkAge();
            }
        });
    }

    private void checkAge() {
        try {
            int age = Integer.parseInt(ageField.getText());
            if (age < 16) {
                resultField.setText("You must be older than 16 years old to apply");
            } else if (age >= 16 && age <= 50) {
                resultField.setText("Your age is suitable for application");
            } else { // greater than 50
                resultField.setText("You must be 50 years old or younger to apply");
            }
        } catch (NumberFormatException ex) {
            resultField.setText("Please enter a valid age.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AgeValidator().setVisible(true);
            }
        });
    }
}
