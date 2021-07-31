import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {

        KurvenDisskussion kurvenDisskussion = new KurvenDisskussion("x^3-1");
        kurvenDisskussion.getNullStelle(2);

    }


}
