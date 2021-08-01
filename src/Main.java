import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {
        KurvenDiskussionInterface kd = new KurvenDiskussion();
        kd.setEquation("3x^2-x+13");
        for(Point p : kd.getRootPlotPoints(-100, 100, 0.01)){
            System.out.println(p.x + "," + p.y);
        }
    }


}
