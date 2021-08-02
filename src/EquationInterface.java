/**
 * Interface for class Interface
 */
public interface EquationInterface {
    /**
     * @return String of the equation
     */
    public String getEquationString();

    /**
     *
     * @param varValue
     * @return calculated value of the equation / f(x)
     */
    public double calculateValue(double varValue);

    /**
     * @return Derivation of the String
     */
    public String getDerivativeString();

    /**
     * @return String
     */
    public String toString();
}