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
        String equation = "x^-0.5";
        KurvenDiskussionInterface kd = new KurvenDiskussion(equation);
        System.out.println(kd.getRootEquationString());
        System.out.println(kd.getNullPointString());
        System.out.println(kd.getMinimaString());
        System.out.println(kd.getMaximaString());

    }
*/

}
