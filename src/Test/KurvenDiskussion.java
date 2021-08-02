package Test;

import java.util.ArrayList;
import java.util.Random;

public class KurvenDiskussion implements KurvenDiskussionInterface{

    private Point nullPoint;
    private Point maxima;
    private Point minima;
    private String rootEquationString;
    private EquationInterface rootEquation;
    private String currentEquationString;
    private EquationInterface currentEquation;
    private Random random = new Random();

    KurvenDiskussion(String equation){
        this.rootEquationString = equation;
        this.rootEquation = new Equation(equation);
        reset();
    }

    public String getEquationString() {
        if(currentEquation == null) throw new NullPointerException("Current equation is null.");
        return currentEquation.getEquationString();
    }

    @Override
    public String getRootEquationString() {
        return rootEquation.toString();
    }

    @Override
    public String getDerivativeString() {
        return currentEquation.getDerivativeString();
    }

    @Override
    public String getNullPointString() {
        reset();
        calculateNullPoint(random.nextInt(10));
        if(nullPoint == null) return "Null Point could not be calculated";
        return nullPoint.toString();

    }

    private void calculateNullPoint(double randomPoint) {
        this.currentEquation = new Equation(getDerivativeString());
        double start = randomPoint;
        for (int i = 0; i < 200; i++) {
            if (currentEquation.calculateValue(start) == 0) throw new IllegalStateException("Division by Zero");
            double x1 = start - rootEquation.calculateValue(start) / currentEquation.calculateValue(start);
            if (Math.abs(start-x1) < 0.000001) {
                this.nullPoint = new Point(Math.round(x1 * 1000.0) / 1000.0, Math.round(rootEquation.calculateValue(x1) * 1000.0) / 1000.0);
                return;
            }
            start = x1;
        }
    }
    @Override
    public String getMaximaString() {
        reset();
        for (int i = -10; i < 10; i++) {
            calculateMaxima(i);
            if(maxima != null) break;
        }
        if(maxima == null) return "Maxima could not be calculated";
        return maxima.toString();
    }

    private void calculateMaxima(double start){
        currentEquation =  new Equation(rootEquation.getDerivativeString());
        KurvenDiskussion kd = new KurvenDiskussion(currentEquation.getEquationString());

        kd.calculateNullPoint(start);
        Point nullPoint = kd.nullPoint;
        if(nullPoint == null) return;
        currentEquation = new Equation(getDerivativeString());
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX < 0){
            maxima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    @Override
    public String getMinimaString() {
        reset();
        for (int i = -10; i < 10; i++) {
            calculateMinima(i);
            if(minima != null) break;
        }
        if(minima == null) return "Minima could not be calculated";
        return minima.toString();
    }

    private void calculateMinima(double start){
        currentEquation =  new Equation(rootEquation.getDerivativeString());
        KurvenDiskussion kd = new KurvenDiskussion(currentEquation.getEquationString());

        kd.calculateNullPoint(start);
        Point nullPoint = kd.nullPoint;
        if(nullPoint == null) return;
        currentEquation = new Equation(getDerivativeString());
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());

        if(calcuatedX > 0){
            minima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }

    }

    @Override
    public double[][] getPlotData(double from, double to, double step) {
        ArrayList <Point> pointArrayList = new ArrayList<>();
        for(double i = from; i <= to; i = i + step){
            pointArrayList.add(new Point(i, rootEquation.calculateValue(i)));
        }
        double [][] dataArr = new double[2][pointArrayList.size()];
        int index = 0;
        for(Point p : pointArrayList){
            dataArr[0][index] = Math.round(p.getX() * 100.0)/100.0 ;
            dataArr[1][index] = Math.round(p.getY() * 100.0)/100.0;
            index++;
        }
        return dataArr;
    }

    @Override
    public void setEquation(String equationString) {
        this.rootEquationString = equationString;
        this.rootEquation = new Equation(this.rootEquationString);
        reset();
    }

    private void reset(){
        this.currentEquation = new Equation(rootEquationString);
        this.currentEquationString = rootEquationString;
        this.nullPoint = null;
        this.maxima = null;
        this.minima = null;
    }

    public void hardreset() {
        rootEquationString = null;
        rootEquation = null;
        reset();
    }

    @Override
    public void setFromToStep(double from, double to, double step) {

    }

    @Override
    public String kurvendiskussion() {
        ArrayList <Point> nullStellen = new ArrayList<>();
        ArrayList <Point> maxStellen = new ArrayList<>();
        ArrayList <Point> minStellen = new ArrayList<>();
        for(int i = -10; i <=10; i++){
            reset();
            nullPoint = null;
            try {
                calculateNullPoint(i);
            }
            catch (IllegalStateException e){

            }
            if(nullPoint != null){
                Point p = new Point(nullPoint.getX(), nullPoint.getY() );
                if (nullStellen.contains(p)==false){
                    nullStellen.add(p);
                }
            }
            reset();
            maxima = null;
            try {
                calculateMaxima(i);
            }
            catch (IllegalStateException e){

            }
            if(maxima != null){
                Point p = new Point(maxima.getX(), maxima.getY() );
                if(maxStellen.contains(p) == false){
                    maxStellen.add(p);
                }
            }
            reset();
            minima = null;
            try {
                calculateMinima(i);
            }
            catch (IllegalStateException e){

            }
            if(minima != null){
                Point p = new Point(minima.getX(), minima.getY() );
                if(minStellen.contains(p) == false){
                    minStellen.add(p);
                }
            }

        }

        StringBuffer kurvenDis = new StringBuffer();
        for(Point p : nullStellen){
            kurvenDis.append("NULL  : " + p.toString() + "\n");
        }
        for(Point p : minStellen){
            kurvenDis.append("MIN   : " + p.toString() + "\n");
        }
        for(Point p : maxStellen){
            kurvenDis.append("MAX   : " + p.toString() + "\n");
        }

        return kurvenDis.toString();
    }

}
