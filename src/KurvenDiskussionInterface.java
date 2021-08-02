import java.io.IOException;
import java.util.ArrayList;

public interface KurvenDiskussionInterface {

    /**
     * Get a list of Points with value from 'from' to 'to' with increament of 'step'
     * @param from
     * @param to
     * @param step
     * @return
     */
    public ArrayList<Point> getRootPlotPoints(double from, double to, double step);

    /**
     * Get a null point of the equation.
     * @return
     */
    public String getNullPointString();

    /**
     * Get a local maxima of the equation
     * @return
     */
    public Point getMaxima();

    /**
     * Get a local minima of the equation
     * @return
     */
    public Point getMinima();

    /**
     * Get a String of the equation after one derivation by x
     * @return
     */
    public String getDerivativeString();

    public String toString();

    /**
     * Get the original equation
     * @return
     */
    public String getRootEquationString();

    /**
     * Reset all values
     */
    public void hardReset();

    /**
     * Save the data generated after the calculations of points from plot points
     * @throws IOException
     */
    public void saveData() throws IOException;

    /**
     * Set the equation to the given String
     * @param equation
     */
    public void setEquation(String equation);

    /**
     * Returns the Strings of Extreme Points
     * @return
     */
    public String getExtremePoint();

    public double [][] getDataArray();


}
