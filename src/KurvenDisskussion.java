import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeMap;

public class KurvenDisskussion {

    private String rootEquationStr;
    private Equation rootEqation;
    private String currentEquationStr;
    private Equation currentEquation;

    KurvenDisskussion(String equationString){
        this.rootEquationStr = equationString;
        this.rootEqation = new Equation(equationString);
        this.currentEquationStr = rootEquationStr;
        this.currentEquation = rootEqation;
    }

    public void getData(double from, double to, double step) throws IOException {
        FileWriter fileWriter = null;
        fileWriter = new FileWriter("data.txt");

        StringBuffer stringBuffer = new StringBuffer("");
        for(double i = -10; i < 10; i = i + 0.01){
            stringBuffer.append(i + " " + currentEquation.calculateValue(i) + "\n");
            System.out.println(i + "  -  " + currentEquation.calculateValue(i));
        }
        fileWriter.write(stringBuffer.toString());
        fileWriter.close();
    }

    public void reset(){
        currentEquation = rootEqation;
        currentEquationStr = rootEquationStr;
    }

    public void getDerivative(){
        currentEquationStr = currentEquation.getDerivative();
        currentEquation = new Equation(currentEquationStr);
    }

    public Equation getRootEqation() {
        return rootEqation;
    }

    public Equation getCurrentEquation() {
        return currentEquation;
    }
}
