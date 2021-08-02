import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {
        KurvenDiskussionInterface kd = new KurvenDiskussion();
        kd.setEquation("2x-3");
        System.out.println(kd.getNullPointString());
    }


}
