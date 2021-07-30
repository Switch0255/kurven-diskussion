import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {

        KurvenDisskussion kurvenDisskussion = new KurvenDisskussion("x^4-x^3+x^2+x-14");
        System.out.println(" Root Equation  : " + kurvenDisskussion.getRootEqation().toString());
        kurvenDisskussion.getDerivative();
        System.out.println(" 1st Derivative : " + kurvenDisskussion.getCurrentEquation().toString());
        kurvenDisskussion.getDerivative();
        System.out.println(" 2nd Derivative : " + kurvenDisskussion.getCurrentEquation().toString());
        kurvenDisskussion.getDerivative();
        System.out.println(" 3rd Derivative : " + kurvenDisskussion.getCurrentEquation().toString());
        kurvenDisskussion.getDerivative();
        System.out.println(" 4th Derivative : " + kurvenDisskussion.getCurrentEquation().toString());
        kurvenDisskussion.getDerivative();
        System.out.println(" 5th Derivative : " + kurvenDisskussion.getCurrentEquation().toString());
    }


}
