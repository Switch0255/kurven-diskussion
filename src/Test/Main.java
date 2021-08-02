package Test;

import org.knowm.xchart.QuickChart;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;

import java.awt.*;

public class Main {


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    KurvenDiskussionGUI window = new KurvenDiskussionGUI();
                    window.getFrame().setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

/*
    public static void main(String [] args){
        String equation = "x^3-x^2-20x";
        KurvenDiskussionInterface kd = new KurvenDiskussion(equation);
        System.out.println(kd.kurvendiskussion());
    }
*/
}
