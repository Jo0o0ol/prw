import javax.swing.*;
import java.awt.event.*;

public class CalcGUI {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");

        JTextField num1 = new JTextField();
        JTextField num2 = new JTextField();
        JButton button = new JButton("Add");
        JLabel result = new JLabel("Result:");

        num1.setBounds(50,20,150,30);
        num2.setBounds(50,60,150,30);
        button.setBounds(50,100,150,30);
        result.setBounds(50,140,200,30);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(num1.getText());
                    double b = Double.parseDouble(num2.getText());

                    result.setText("Result: " + (a+b));
                } catch(Exception ex){
                    result.setText("Error");
                }
            }
        });

        frame.add(num1);
        frame.add(num2);
        frame.add(button);
        frame.add(result);

        frame.setSize(300,250);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}