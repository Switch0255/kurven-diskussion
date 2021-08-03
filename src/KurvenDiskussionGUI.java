
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.knowm.xchart.QuickChart;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;

/*
Before Starting, download the XY Chart from https://knowm.org/open-source/XChart/
 */

/**
 * GUI For the class KurvenDiskussion
 */
public class KurvenDiskussionGUI {

    private KurvenDiskussionInterface kd;

    private JFrame frame;
    private JTextField equationInputField;
    private JLabel equationInputLabel;
    private JButton btn_calculatePoints;
    private JButton btn_calculateNullPoints;
    private JButton btn_calculateGraph;
    private JButton btn_calculateMaxima;
    private JButton btn_calculateMinima;
    private XYChart chart;
    private SwingWrapper<XYChart> sw;

    public JFrame getFrame() {
        return frame;
    }

    public KurvenDiskussionGUI(){
        initialize();
    }

    private void initialize(){
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new GridLayout(10,1));
        kd = new KurvenDiskussion("0");
        equationInputField = new JTextField();
        equationInputLabel = new JLabel("Enter your equation");

        JLabel outputLabel = new JLabel();

        btn_calculateGraph = new JButton("Graph");

        btn_calculateMinima = new JButton("Minima");
        btn_calculateMinima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    kd.setEquation(equationInputField.getText());
                    outputLabel.setText(kd.getMinimaString());

                }
                catch (IllegalArgumentException eqE){
                    JOptionPane.showMessageDialog(frame, eqE.getMessage());
                }
                catch (IllegalStateException eQx){
                    outputLabel.setText("Minima Not Found");
                }
            }
        });

        btn_calculateMaxima = new JButton("Maxima");
        btn_calculateMaxima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    kd.setEquation(equationInputField.getText());
                    outputLabel.setText(kd.getMaximaString());

                }
                catch (IllegalArgumentException eqE){
                    JOptionPane.showMessageDialog(frame, eqE.getMessage());
                }
                catch (IllegalStateException eQx){
                    outputLabel.setText("Maxima Not Found");
                }
            }
        });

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
                try{
                    kd.setEquation(equationInputField.getText());
                    outputLabel.setText(kd.getNullPointString());

                }
                catch (Exception eqE){
                    JOptionPane.showMessageDialog(frame, eqE.getMessage());
                }
            }
        });

        btn_calculateGraph.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{
                    kd.setEquation(equationInputField.getText());
                    Thread t = new Thread(new Runnable() {
                        @Override
                        public void run() {
                            double [][] dataArray = kd.getPlotData(-10, 10, 0.1);
                            try{
                                if(chart == null){
                                    chart = QuickChart.getChart("Simple XChart Graph of the Equation", "X-Value", "Y-Value", kd.getRootEquationString(), dataArray[0], dataArray[1]);
                                    sw = new SwingWrapper<XYChart>(chart);
                                    sw.displayChart();
                                }
                                else {
                                    chart.addSeries(kd.getRootEquationString(), dataArray[0], dataArray[1]);
                                    sw.repaintChart();
                                }
                            }
                            catch (IllegalArgumentException iae){
                                JOptionPane.showMessageDialog(frame, iae.getMessage());
                            }
                        }
                    });
                    t.start();
                }
                catch (IllegalArgumentException eqE){
                    JOptionPane.showMessageDialog(frame, eqE.getMessage());
                }

            }
        });

        /*
        JButton btn_kd = new JButton("Discuss");
        btn_kd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kd.setEquation(equationInputField.getText());
                outputLabel.setText( kd.kurvendiskussion());
                Thread t = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        double [][] dataArray = kd.getPlotData(-10, 10, 0.1);
                        if(chart == null){
                            chart = QuickChart.getChart("Simple XChart Graph of the Equation", "X-Value", "Y-Value", kd.getRootEquationString(), dataArray[0], dataArray[1]);
                            SwingWrapper<XYChart> sw = new SwingWrapper<XYChart>(chart);
                            sw.displayChart();
                        }
                        else {
                            chart.addSeries(kd.getRootEquationString(), dataArray[0], dataArray[1]);
                            sw.repaintChart();
                        }
                    }
                });
                t.start();
            }
        });

         */
        frame.getContentPane().add(equationInputField);
        frame.getContentPane().add(btn_calculateNullPoints);
        frame.getContentPane().add(btn_calculateGraph);
        frame.getContentPane().add(btn_calculateMaxima);
        frame.getContentPane().add(btn_calculateMinima);
//        frame.getContentPane().add(btn_kd);
        frame.getContentPane().add(outputLabel);


    }




}
