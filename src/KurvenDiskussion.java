import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * This class calculates the null points and maxima and minima of a simple equation.
 * @author Sujaya Shrestha
 */
public class KurvenDiskussion implements KurvenDiskussionInterface{

    private EquationInterface rootEquation;
    private EquationInterface currentEquation;
    private String rootEquationString;
    private String currentEquationString;
    private Point nullStelle;
    private Point tiefPunkt;
    private Point hochPunkt;
    private Random random = new Random();
    private ArrayList <Point> pointArrayList;
    public KurvenDiskussion(String equationString){
        this.rootEquationString = equationString;
        this.rootEquation = new Equation(equationString);
        this.currentEquationString = rootEquationString;
        this.currentEquation = rootEquation;
    }

    public KurvenDiskussion(){
        this.rootEquationString = "0";
        this.rootEquation = new Equation(rootEquationString);
        reset();
    }

    /**
     * Get a list of Points with value from 'from' to 'to' with increament of 'step'
     * @param from
     * @param to
     * @param step
     * @return
     */
    @Override
    public ArrayList<Point> getRootPlotPoints(double from, double to, double step) {
        if(pointArrayList == null){
            pointArrayList = new ArrayList<>();
        }
        else{
            while(pointArrayList.size() > 0){
                pointArrayList.remove(0);
            }
        }

        for(double i = from; i <= to; i = i + step){
            Point point = new Point(i, currentEquation.calculateValue(i));
            pointArrayList.add(point);
        }
        return pointArrayList;
    }

    /**
     * Calculates and returns the null point
     * @return nullstelle
     */
    @Override
    public Point getNullPoint() {
        calculateNullStelle(random.nextInt(1000));
        return nullStelle;
    }

    /**
     * Calculates and returns the maxima if it is found
     * @return
     */
    @Override
    public Point getMaxima() {
        calculateExtremePoint();
        if(hochPunkt == null) throw new IllegalStateException("Maxima not found");
        return hochPunkt;
    }

    /**
     * calculates and returns the maxima if it is found
     * @return
     */
    @Override
    public Point getMinima() {
        calculateExtremePoint();
        if(tiefPunkt == null) throw new IllegalStateException("Minima not found");
        return tiefPunkt;
    }

    /**
     * Calculates the minima and maxima if it is found
     */
    private void calculateExtremePoint(){
        reset();
        currentEquation =  new Equation(getDerivativeString());
        KurvenDiskussion kd = new KurvenDiskussion(this.currentEquationString);
        int random = new Random().nextInt(100);
        kd.calculateNullStelle(random);

        Point nullPoint = kd.getNullPoint();
        currentEquation = new Equation(getDerivativeString());
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX > 0){
            tiefPunkt = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
        if(calcuatedX < 0){
            hochPunkt = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    /**
     * Calculate the derivative of the Equation and return it as a String
     * @return String of the derived equation
     */
    @Override
    public String getDerivativeString() {
        return currentEquation.getDerivativeString();
    }

    /**
     * Getter for the original equation
     * @return
     */
    @Override
    public String getRootEquationString() {
        return rootEquationString;
    }

    /**
     * Sets everything to null
     */
    @Override
    public void hardReset() {
        this.rootEquationString = "";
        this.rootEquation = null;
        reset();
    }

    /**
     * Calculates the null point from a given point 'x'
     * @param x
     */
    private void calculateNullStelle(double x){
        reset();
        this.currentEquation = new Equation(getDerivativeString());
        double start = x;

        for(int i=0; i<200; i++){
            if(currentEquation.calculateValue(start)==0) throw new IllegalStateException("Division by Zero");
            double x1 = start - rootEquation.calculateValue(start) / currentEquation.calculateValue(start);
            if(x1==start){
                this.nullStelle = new Point(x1, rootEquation.calculateValue(x1));
            }
            start = x1;
        }
        this.nullStelle = new Point(start, rootEquation.calculateValue(start));
    }

    /**
     * Sets everything to its root equation
     */
    private void reset() {
        currentEquation = rootEquation;
        currentEquationString = rootEquationString;
        nullStelle = null;
        tiefPunkt = null;
        hochPunkt = null;
    }

    /**
     * Saves the data generated from calculated points from a range
     * @throws IOException
     * @throws IllegalArgumentException
     */
    @Override
    public void saveData() throws IOException, IllegalArgumentException {
        if(pointArrayList == null){
            throw new IllegalStateException("The List is Empty. Please calculate the data first.");
        }
        FileWriter fileWriter = new FileWriter("data.txt");
        StringBuffer stringBuffer = new StringBuffer("");
        for(Point p : pointArrayList){
            stringBuffer.append(p.getX() + " " + p.getY() + "\n");
        }
        fileWriter.write(stringBuffer.toString());
        fileWriter.close();
    }

    /**
     * Sets the equation of Class
     * @param equation
     */
    @Override
    public void setEquation(String equation) {
        this.rootEquationString = equation;
        this.rootEquation = new Equation(equation);
        reset();
    }
}
