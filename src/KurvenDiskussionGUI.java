import plotter.Graphic;
import plotter.Plotter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
Before Starting, download the XY Chart from https://knowm.org/open-source/XChart/
 */

/**
 * GUI For the class KurvenDiskussion
 */
public class KurvenDiskussionGUI{
    Graphic graphic ;
    Plotter plotter;
    JTextField input_field;
    KurvenDiskussionInterface kd;

    KurvenDiskussionGUI(){
        init();
    }

    private void init(){
        graphic = new Graphic("Kurven  Diskussion");
        kd = new KurvenDiskussion("");
        input_field = new JTextField("");
        plotter = graphic.getPlotter();

        plotter.nextVector();
        plotter.setXLine(0);
        plotter.setYLine(0);
        graphic.addNorthComponent(input_field);
        JTextArea textArea = new JTextArea("");
        JButton plot_btn = new JButton("Plot");
        plot_btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kd.setEquation(input_field.getText());
                zeichen(graphic.getPlotter());
                textArea.setText(kd.kurvendiskussion());
            }
        });
        graphic.addNorthComponent(plot_btn);
        JButton reset = new JButton("Derivative");
        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kd.setEquation(input_field.getText());
                kd.setEquation(kd.getDerivativeString());
                zeichen(plotter);
            }
        });

        graphic.addSouthComponent(textArea);
        graphic.addNorthComponent(reset);

    }

    private void zeichen(Plotter plotter){
        plotter.nextVector();
        double [][] arrData = kd.getPlotData(-10,10,0.001);

        for(int i = 0; i< arrData[0].length; i++) plotter.add(arrData[0][i],arrData[1][i]);
        plotter.update(plotter.getGraphics());
    }

    public static void main(String[] args){
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    KurvenDiskussionGUI window = new KurvenDiskussionGUI();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });


    }
}