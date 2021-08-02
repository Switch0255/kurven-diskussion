
public class EquationPart implements EquationPartInterface{
    private double constant;
    private char variable;
    private double variablePower;

    private String equationPartString;

    /**
     * Constructor for the class
     * @param equationPartString The part of the equation.
     */
    public EquationPart(String equationPartString){
        this.equationPartString = equationPartString;
        initialize();
    }

    /**
     * Initializes the field of the class
     */
    private void initialize(){
        char [] equationPartStringCharArr = equationPartString.toCharArray();   // Turn the equation to char array
        StringBuffer constant = new StringBuffer("");
        StringBuffer powerVariable = new StringBuffer("");
        boolean variableFound = false;
        boolean powerFound = false;

        for(char c : equationPartStringCharArr){
            if((Character.isDigit(c) || c =='-' || c == '.') && !variableFound) constant.append(c);                         // if the element is a number, and the variable has not been found yet, consider element as a part of constant of the equation
            if((Character.isDigit(c) || c =='-' || c == '.') && variableFound && powerFound) powerVariable.append(c);       // if the element is a number, and the variable has been found, consider the element as a part of the power of the variable
            if(c == '^') powerFound = true;                                                                                 // Signal for the start of power for the variable
            if(Character.isLetter(c)){                                                                                      // if the element of a letter, variable has been found and initialized
                variable = c;
                variableFound = true;
            }
        }
        this.constant = (constant.toString().equals("")) ? 1 : (constant.toString().equals("-")) ? -1 : Double.parseDouble(constant.toString());    // if no definite constant is found, the constant is one, if the constant is '-' then the the constant is -1
        this.variablePower = (powerVariable.toString().equals("")) ? 1 : Double.parseDouble(powerVariable.toString());                              // if no definite power is found, the power is one
    }

    /**
     * Getter for the given part of the equation
     * @return
     */
    public String getEquationPartString() {
        return equationPartString;
    }

    /**
     * Turn the Object to String
     * @return
     */
    @Override
    public String toString() {
        if(constant == 0) return "+0";                                                  // Return 0 if the constant is 0
        if(variablePower == 0 || !Character.isLetter(variable)){                        // Return only constant if the variable power is 0 or if the the variable does not exist
            if(constant < 0) return ""+constant;
            return "+"+constant;
        }
        StringBuffer equationPartString = new StringBuffer("");                         //
        if(constant > 0) equationPartString.append("+");
        equationPartString.append(constant + ""+ variable +"^"+variablePower);
        return equationPartString.toString();
    }

    /**
     * Returns the value after calculation of the equation part with a given value for variable
     * @param variableValue
     * @return
     */
    @Override
    public double getValue(double variableValue) {
        return calculateValue(variableValue);
    }

    /**
     * Getter for the constant
     * @return constant
     */
    @Override
    public double getConstant() {
        return constant;
    }

    /**
     * Return the derivation of the part equation.
     * Formaula:
     * u(x) = ax^b
     * u'(x) = ab*x^(b-1)
     * @return
     */
    @Override
    public String getDerivativeString() {
        // Variable is not available or if the power of the variable is 0, then return 0
        if(!Character.isLetter(variable) || variablePower == 0) return "0";
        // Return a new String of a new Object of the class with constant * variablePower * variable ^ (variablePower-1)
        // a * b * x ^ (b-1)
        return new EquationPart( (constant * variablePower) + "" + variable + "^" + (variablePower-1)).toString();
    }

    /**
     * Calculates the value of the equation with a given variable value
     * @param variableValue
     * @return
     */
    private double calculateValue(double variableValue){
        // if varibale does not exits, return the constant
        if(!Character.isLetter(variable)) return constant;
        // Return the constant * variable ^ variablePower
        // y = ax^b
        return constant * Math.pow(variableValue, variablePower);
    }

}
