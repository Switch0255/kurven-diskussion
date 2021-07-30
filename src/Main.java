import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String [] args) throws IOException {
/*
        Equation eq = new Equation("1-x^-1");

        FileWriter fileWriter = new FileWriter("data.txt");
        StringBuffer stringBuffer = new StringBuffer("");
        for(double i = -10; i < 10; i = i + 0.01){
            stringBuffer.append(i + " " + eq.calculateValue(i) + "\n");
            System.out.println(i + "  -  " + eq.calculateValue(i));
        }
        fileWriter.write(stringBuffer.toString());
        fileWriter.close();

 */

        EquationPart equationPart = new EquationPart("+2x^");
        System.out.println(equationPart.getDerivative());

    }


}
