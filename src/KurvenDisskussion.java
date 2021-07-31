import java.io.FileWriter;
import java.io.IOException;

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

    public void getNullStelle(double x){
        reset();
        getDerivative();
        double start = x;
        for(int i=0; i<20; i++){
            if(currentEquation.calculateValue(start)==0) throw new IllegalStateException("Division by Zero");
            double x1 = start - rootEqation.calculateValue(start) / currentEquation.calculateValue(start);
            System.out.println("x : " + start + " ; x1 : " + x1);
            if(x1==start) break;
            start = x1;
        }
    }

}
