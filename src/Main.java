import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {

        KurvenDisskussion kurvenDisskussion = new KurvenDisskussion("x^4-x2-64");
        kurvenDisskussion.calculateNullStelle(4);
        //kurvenDisskussion.calculateNullStelle(4);
        //kurvenDisskussion.calculateExtremePoint();

    }


}
