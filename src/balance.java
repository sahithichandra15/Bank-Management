import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class balance extends JFrame {

    String pin;

    balance(String pin) {
        this.pin = pin;

        setLayout(null);

        JLabel label = new JLabel("Your Balance");
        label.setBounds(150, 50, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        add(label);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setBounds(150, 100, 300, 30);
        add(balanceLabel);

        try {
            Connn c = new Connn();
            ResultSet rs = c.statement.executeQuery("select * from bank where pin='" + pin + "'");

            int balance = 0;
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            balanceLabel.setText("Rs. " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(400, 300);
        setLocation(500, 200);
        setVisible(true);
    }
}