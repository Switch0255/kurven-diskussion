import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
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
    private Point minima;
    private Point maxima;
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

    @Override
    public String getNullPointString() {
        calculateNullStelle(random.nextInt(10));
        if(this.nullStelle.getY() != 0.0) throw new IllegalStateException("Null point not found");
        return nullStelle.toString();
    }

    /**
     * Calculates and returns the null point
     * @return nullstelle
     */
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
        calculateMaxima();
        if(maxima == null) throw new IllegalStateException("Maxima not found");
        return maxima;
    }

    /**
     * calculates and returns the maxima if it is found
     * @return
     */
    @Override
    public Point getMinima() {
        calculateMinima();
        if(minima == null) throw new IllegalStateException("Minima not found");
        return minima;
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
            minima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
        if(calcuatedX < 0){
            maxima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    private void calculateMinima(){
        reset();
        currentEquation =  new Equation(getDerivativeString());
        KurvenDiskussion kd = new KurvenDiskussion(this.currentEquationString);
        int random = new Random().nextInt(100);
        kd.calculateNullStelle(random);

        Point nullPoint = kd.getNullPoint();
        currentEquation = new Equation(getDerivativeString());
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX > 0){
            minima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    private void calculateMaxima(){
        reset();
        currentEquation =  new Equation(getDerivativeString());
        KurvenDiskussion kd = new KurvenDiskussion(this.currentEquationString);
        int random = new Random().nextInt(100);
        kd.calculateNullStelle(random);

        Point nullPoint = kd.getNullPoint();
        currentEquation = new Equation(getDerivativeString());
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX < 0){
            maxima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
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
            System.out.println("X1 : " + x1 + " -- start : " +start);
            if(Math.round(x1*1000.0)/1000.0  == Math.round(start*1000.0)/1000.0){
                this.nullStelle = new Point(Math.round(x1*1000.0)/1000.0, Math.round(rootEquation.calculateValue(x1) *1000.0)/1000.0 );
                return;
            }
            start = x1;
        }
        this.nullStelle = new Point(Math.round(start*1000.0)/1000.0, Math.round(rootEquation.calculateValue(start) *1000.0)/1000.0);
    }

    /**
     * Sets everything to its root equation
     */
    private void reset() {
        currentEquation = rootEquation;
        currentEquationString = rootEquationString;
        nullStelle = null;
        minima = null;
        maxima = null;
        pointArrayList = null;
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
    public void setEquation(String equation) throws IllegalArgumentException {
        if(equation.equals("") || equation == null) throw new IllegalArgumentException("Equation is null");
        this.rootEquationString = equation;
        this.rootEquation = new Equation(equation);
        reset();
    }

    @Override
    public String getExtremePoint() {
        calculateExtremePoint();
        if(minima == null && maxima == null){
            return "No Extreme points found";
        }
        if(minima == null && maxima != null){
            return "Maxima : " + maxima.toString();
        }
        if(maxima == null && minima != null){
            return "Minima : " + minima.toString();
        }
        return "Minima : " + minima.toString() + "\n" + "Maxima : " + maxima.toString();
    }

    @Override
    public double[][] getDataArray() {
        calculatePlotPoints(-10, 10, 0.01);
        double dataArray[][] = new double[2][pointArrayList.size()];
        int index = 0;
        for(Point p : pointArrayList){
            dataArray[0][index] = p.getX();
            dataArray[1][index] = p.getY();
            System.out.println(p.getX() + " " + p.getY());
            index++;
        }
        return dataArray;
    }

    public void calculatePlotPoints(double from, double to, double step) {
        if(pointArrayList == null){
            pointArrayList = new ArrayList<>();
        }
        else{
            while(pointArrayList.size() > 0){
                pointArrayList.remove(0);
            }
        }

        for(double i = from; i <= to; i = i + step){
            Point point = new Point(Math.round(i *1000.0)/1000.0, Math.round(currentEquation.calculateValue(i) *1000.0)/1000.0 );
            pointArrayList.add(point);
        }
    }
}
