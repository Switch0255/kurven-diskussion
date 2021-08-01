import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KurvenDiskussionGUI {

    private KurvenDiskussionInterface kd;

    private JFrame frame;
    private JTextField equationInputField;
    private JLabel equationInputLabel;
    private JButton btn_calculatePoints;
    private JButton btn_calculateNullPoints;
    private JButton btn_calculateExtremePoints;

    public KurvenDiskussionGUI(){
        initialize();
    }

    private void initialize(){
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new GridLayout(10,1));
        kd = new KurvenDiskussion();
        equationInputField = new JTextField();
        equationInputLabel = new JLabel("Enter your equation");

        JLabel outputLabel = new JLabel();

        btn_calculateExtremePoints = new JButton("Extreme Points");
        btn_calculateNullPoints = new JButton("Null Points");
        btn_calculatePoints = new JButton("Calculate Points");

        btn_calculatePoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kd.setEquation(equationInputField.getText());
            }
        });

        btn_calculateNullPoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kd.setEquation(equationInputField.getText());
                outputLabel.setText(kd.getNullPoint().toString());
            }
        });

        frame.getContentPane().add(equationInputField);
        frame.getContentPane().add(btn_calculateNullPoints);
        frame.getContentPane().add(outputLabel);

    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    KurvenDiskussionGUI window = new KurvenDiskussionGUI();
                    window.frame.setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }


}
