import java.util.ArrayList;
import java.util.Random;

public class KurvenDiskussion implements KurvenDiskussionInterface{

    private Point nullPoint;
    private Point maxima;
    private Point minima;
    private ArrayList<Point> nullPointList;
    private ArrayList<Point> maxPointList;
    private ArrayList<Point> minPointList;
    private String rootEquationString;
    private EquationInterface rootEquation;
    private String currentEquationString;
    private EquationInterface currentEquation;
    private Random random = new Random();

    /**
     * Constructor for the class
     * @param equation
     */
    KurvenDiskussion(String equation){
        this.rootEquationString = equation;
        this.rootEquation = new Equation(equation);
        reset();
    }

    /**
     * Getter for the String of the equation
     * @return
     */
    public String getEquationString() {
        if(currentEquation == null) throw new NullPointerException("Current equation is null.");
        return currentEquation.getEquationString();
    }

    /**
     * Getter for the main string of the main Equation
     * @return
     */
    @Override
    public String getRootEquationString() {
        return rootEquation.toString();
    }

    /**
     * Returns the derivative of the equation
     * @return
     */
    @Override
    public String getDerivativeString() {
        return currentEquation.getDerivativeString();
    }

    private void calculateNullPointAll(){
        this.currentEquation = new Equation(rootEquation.getDerivativeString());
        if(nullPointList == null) nullPointList = new ArrayList<>();
        while (nullPointList.isEmpty() == false) nullPointList.remove(0);
        for(int i = -10; i<=10; i++){
            double x = i;
            for(int j = 0; j< 200; j++){
                if(currentEquation.calculateValue(i) == 0) continue;
                double x1 = x - rootEquation.calculateValue(x)/currentEquation.calculateValue(x);
                if(Math.abs(x-x1) < 0.000001){
                    Point np = new Point(Math.round(x1 * 1000.0) / 1000.0, Math.round(rootEquation.calculateValue(x1) * 1000.0) / 1000.0);
                    if(nullPointList.contains(np) == false) nullPointList.add(np);
                    this.nullPoint = np;
                    break;
                }
                x = x1;
            }
        }
    }

    /**
     * Retuns the String of Local Null Points of the equation via Newtons Method
     * @return
     */
    @Override
    public String getNullPointString() {
        reset();
//        calculateNullPoint(random.nextInt(10));                        // Randomly select the point to start the search
        calculateNullPointAll();
        if(nullPoint == null) return "Null Point could not be calculated";
        StringBuffer sb = new StringBuffer("Null Points : \n");
        for(Point p : nullPointList){
            sb.append(p.toString() + " \n");
        }
        return sb.toString();

    }

    /**
     * Calculate the Null Point of the Equation and sets the field nullPoint
     * @param randomPoint
     */
    private void calculateNullPoint(double randomPoint) {
        // Take the current is root equation (reset() in getNullPointString())
        // Current Equation is now the derivative of the root equation
        this.currentEquation = new Equation(getDerivativeString());
        double start = randomPoint;
        // Iterate 200 times to find the null point, stop when null point is found
        for (int i = 0; i < 200; i++) {
            // Division by 0 is not allowed
            if (currentEquation.calculateValue(start) == 0) throw new IllegalStateException("Division by Zero");
            // Implementation of the formula : x1 = x - f(x) / f'(x)
            double x1 = start - rootEquation.calculateValue(start) / currentEquation.calculateValue(start);
            // Approximation to 6 Decimal
            if (Math.abs(start-x1) < 0.000001) {
                this.nullPoint = new Point(Math.round(x1 * 1000.0) / 1000.0, Math.round(rootEquation.calculateValue(x1) * 1000.0) / 1000.0);
                return;
            }
            start = x1;
        }
    }

    /**
     * Getter for String of Point of Local Maxima
     * @return maxima.toString()
     */
    @Override
    public String getMaximaString() {
        reset();
        // search for maxima from in range of -10 to +10
        // stop when a local maxima is found
        /*
        for (int i = -10; i < 10; i++) {
            calculateMaxima(i);
            if(maxima != null) break;
        }
         */
        calculateAllMaxima();
        if(maxPointList.size() == 0 || maxPointList == null) return "Maxima could not be calculated";

        StringBuffer sb = new StringBuffer("Max Points : \n");
        for(Point p : maxPointList){
            sb.append(p.toString() + " \n");
        }

        return sb.toString();
    }

    private void calculateAllMaxima(){
        if(maxPointList == null) maxPointList = new ArrayList<>();
        while(maxPointList.size() > 0) maxPointList.remove(0);
        for(int i = -10; i <= 10; i++){
            maxima = null;
            calculateMaxima(i);
            if(maxima != null && maxPointList.contains(maxima)==false) maxPointList.add(new Point(maxima.getX(), maxima.getY()));
        }
    }

    /**
     * Calculate the local maxima of the equation from newtons method. Search starts from a given point
     * @param start
     */
    private void calculateMaxima(double start){
        // Current equation is root equation (reset() is used in getMaximaString())
        // Current equation is the derivation of the root equation
        currentEquation =  new Equation(rootEquation.getDerivativeString());
        // Create a new Class Object of 1st Derivation Equation
        KurvenDiskussion kd = new KurvenDiskussion(currentEquation.getEquationString());
        // Calculate the null point of the 1st derivation
        kd.calculateNullPoint(start);
        Point nullPoint = kd.nullPoint;
        // Stop if nullpoint of the derivation is not found
        if(nullPoint == null) return;
        // Current equation is now 2nd Derivation / f''(x) /
        currentEquation = new Equation(getDerivativeString());
        // Implementation of : y'' = f''(x) , where x is the null point of f'(x)
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());
        // If y'' < 0, then the point is maximima.
        if(calcuatedX < 0){
            maxima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    /**
     * Getter for local minima of the equation
     * @return minima.toString()
     */
    @Override
    public String getMinimaString() {
        reset();
        calculateAllMinima();
        if(minPointList.size() == 0 || minPointList == null) return "Minima could not be calculated";
        StringBuffer sb = new StringBuffer("Minima Points : \n");
        for(Point p : minPointList) sb.append(p.toString() + " \n");
        return sb.toString();
    }
    private void calculateAllMinima(){
        if(minPointList == null) minPointList = new ArrayList<>();
        while(maxPointList.size() > 0) minPointList.remove(0);
        for(int i = -10; i <= 10; i++){
            minima = null;
            calculateMinima(i);
            if(minima != null){
                if(minPointList.contains(minima)==false) minPointList.add(new Point(minima.getX(), minima.getY()));
            }
        }
    }
    private void calculateMinima(double start){
        // Current equation is root equation (reset() is used in getMaximaString())
        // Current equation is the derivation of the root equation
        currentEquation =  new Equation(rootEquation.getDerivativeString());
        // Create a new Class Object of 1st Derivation Equation
        KurvenDiskussion kd = new KurvenDiskussion(currentEquation.getEquationString());
        // Calculate the null point of the 1st derivation
        kd.calculateNullPoint(start);
        Point nullPoint = kd.nullPoint;
        // Stop if null point is not found
        if(nullPoint == null) return;
        // Current equation is now 2nd Derivation / f''(x) /
        currentEquation = new Equation(getDerivativeString());
        // Implementation of : y'' = f''(x) , where x is the null point of f'(x)
        double calcuatedX = currentEquation.calculateValue(nullPoint.getX());
        // If y'' < 0, then the point is maximima.
        if(calcuatedX > 0){
            minima = new Point(nullPoint.getX(), rootEquation.calculateValue(nullPoint.getX()));
        }
    }

    /**
     * Return a 2D Array of data to plot the graph
     *
     * one array contains the x value and the correspoding position in the other array is the y value
     * @param from
     * @param to
     * @param step
     * @return
     */
    @Override
    public double[][] getPlotData(double from, double to, double step) {
        ArrayList <Point> pointArrayList = new ArrayList<>();
        for(double i = from; i <= to; i = i + step){
            // Create a new Point (x, f(x))
            pointArrayList.add(new Point(i, rootEquation.calculateValue(i)));
        }
        double [][] dataArr = new double[2][pointArrayList.size()];
        int index = 0;
        for(Point p : pointArrayList){
            // Input only upto 2 decimal places
            dataArr[0][index] = Math.round(p.getX() * 100.0)/100.0 ;
            dataArr[1][index] = Math.round(p.getY() * 100.0)/100.0;
            index++;
        }
        return dataArr;
    }

    /**
     * Setter for equation for the class
     * @param equationString
     */
    @Override
    public void setEquation(String equationString) {
        this.rootEquationString = equationString;
        this.rootEquation = new Equation(this.rootEquationString);
        reset();
    }

    /**
     * Resets the current equation to root equation. Sets other fields to null
     */
    private void reset(){
        this.currentEquation = new Equation(rootEquationString);
        this.currentEquationString = rootEquationString;
        this.nullPoint = null;
        this.maxima = null;
        this.minima = null;
    }

    /**
     * Set everything to null
     */
    public void hardreset() {
        rootEquationString = null;
        rootEquation = null;
        reset();
    }

    /**
     * Calculate through every point from range -10 to +10 to find nullPoints, maxima and minima
     * @return
     */
    @Override
    public String kurvendiskussion() {
        // Lists for each points
        ArrayList <Point> nullStellen = new ArrayList<>();
        ArrayList <Point> maxStellen = new ArrayList<>();
        ArrayList <Point> minStellen = new ArrayList<>();
        for(int i = -10; i <=10; i++){
            reset();
            nullPoint = null;
            try {
                calculateNullPoint(i);
            }
            // Possible division by zero exception thrown at calculateNullPoint()
            catch (IllegalStateException e){

            }
            if(nullPoint != null){
                Point p = new Point(nullPoint.getX(), nullPoint.getY() );
                // If list contains the point, skip
                if (nullStellen.contains(p)==false){
                    nullStellen.add(p);
                }
            }
            reset();
            maxima = null;
            try {
                calculateMaxima(i);
            }
            // Possible division by zero exception thrown at calculateNullPoint()
            catch (IllegalStateException e){

            }
            if(maxima != null){
                Point p = new Point(maxima.getX(), maxima.getY() );
                // If list contains the point, skip
                if(maxStellen.contains(p) == false){
                    maxStellen.add(p);
                }
            }
            reset();
            minima = null;
            try {
                calculateMinima(i);
            }
            // Possible division by zero exception thrown at calculateNullPoint()
            catch (IllegalStateException e){

            }
            if(minima != null){
                // If list contains the point, skip
                Point p = new Point(minima.getX(), minima.getY() );
                if(minStellen.contains(p) == false){
                    minStellen.add(p);
                }
            }
        }
        // Addup everything to a stringbuffer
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
