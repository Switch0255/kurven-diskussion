import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class KurvenDisskussion {

    private String rootEquationStr;
    private Equation rootEqation;
    private String currentEquationStr;
    private Equation currentEquation;
    class Point{
        double x;
        double y;

        Point(double x, double y){
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }
    }
    private Point nullstelle;
    private Point hochpunkt;
    private Point tiefpunkt;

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

    public void calculateExtremePoint(){
        reset();
        getDerivative();
        KurvenDisskussion kd = new KurvenDisskussion(this.currentEquationStr);
        int random = new Random().nextInt(10);
        kd.calculateNullStelle(random);

        Point nullPoint = kd.getNullstelle();
        getDerivative();

        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX > 0){
            System.out.println("Tief Punkt : (" + nullPoint.getX() + ", " + rootEqation.calculateValue(nullPoint.getX()) + ")");
        }
        if(calcuatedX < 0){
            System.out.println("Hoch Punkt : (" + nullPoint.getX() + ", " + rootEqation.calculateValue(nullPoint.getX()) + ")");
        }

    }

    public Point getNullstelle() {
        return nullstelle;
    }

    public void calculateNullStelle(double x){
        reset();
        getDerivative();
        double start = x;

        for(int i=0; i<200; i++){
            if(currentEquation.calculateValue(start)==0) throw new IllegalStateException("Division by Zero");
            double x1 = start - rootEqation.calculateValue(start) / currentEquation.calculateValue(start);
            System.out.println("x : " + start + " ; x1 : " + x1);
            if(x1==start){
                nullstelle = new Point(x1, rootEqation.calculateValue(x1));
                System.out.println("Null Point : ("+nullstelle.getX() + ", " + nullstelle.getY() +")");
                return;
            }
            start = x1;
        }
        nullstelle = new Point(start, rootEqation.calculateValue(start));
        System.out.println("Null Point : ("+nullstelle.getX() + ", " + nullstelle.getY() +")");
    }

}
