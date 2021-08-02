
import java.util.ArrayList;

public class Equation implements EquationInterface{

    private String equationString;
    /**
     * List with all the ports of the equation
     */
    private ArrayList <EquationPartInterface> equationPartsList;

    /**
     * Constructor for the class
     * @param equationString
     */
    public Equation(String equationString){
        this.equationString = equationString;
        this.equationPartsList = new ArrayList<>();
        init();
    }

    /**
     * Initializes the Equation class
     */
    private void init(){
        // char Array to iterate through each element in the Equation String
        char [] equationCharArr = this.equationString.toCharArray();
        // Index for the start of the part of the equation
        int prev = 0;
        StringBuffer partEquation = new StringBuffer("");
        // Iterate through each element of the equation char array. Skip the first element because it is not necessary
        for(int i = 1; i< equationCharArr.length; i++){
            // If the current element is ('+' or '-') and (previous element is not ^)
            // Empty the partEquation StringBuffer Object
            // Go through the Elements from the 'prev' Index to current Index // prec is the last postion of + or -
            if((equationCharArr[i] == '+' || equationCharArr[i] == '-') && equationCharArr[i-1] != '^'){
                partEquation.delete(0, partEquation.length());
                for(int j = prev; j < i; j++){
                    partEquation.append(equationCharArr[j]);
                }
                // Create a partEquation Object and add to the List of all Part Equations of the equation
                equationPartsList.add(new EquationPart(partEquation.toString()));
                prev = i;
            }
        }
        // Empty the partEquation StringBuffer Object
        partEquation.delete(0, partEquation.length());
        // REPEAT : Go through the Elements from the 'prev' Index to current Index // prec is the last postion of + or -
        // REASON : To not lose the last part of the equation.
        for(int j = prev; j < equationCharArr.length; j++){
            partEquation.append(equationCharArr[j]);
        }
        equationPartsList.add(new EquationPart(partEquation.toString()));

    }

    /**
     * Returns the String of the equation
     * @return
     */
    @Override
    public String getEquationString() {
        return this.equationString;
    }

    /**
     * Calculate the total value of the equation with a given value of the variable
     * @param varValue
     * @return totalValue or f(x)
     */
    @Override
    public double calculateValue(double varValue) {
        Double totalValue = null;
        // Go through each part of the equation in the list
        for(EquationPartInterface equationPartInterface : equationPartsList){
            // If total value is not initialized, initialize.
            // If totalValue is already inititalized, add to the value
            totalValue = (totalValue == null) ? equationPartInterface.getValue(varValue) : totalValue + equationPartInterface.getValue(varValue);
        }
        // If the value not initialized, Throw an error
        if(totalValue == null) throw new IllegalStateException("Error : Unable to calculate");
        return totalValue;
    }

    /**
     * Returns the 1st derivation of the equation or f'(x)
     * @return
     */
    @Override
    public String getDerivativeString() {
        StringBuffer devString = new StringBuffer();
        // Add the Strings of derivated equations of each part of the Equation
        for(EquationPartInterface equationPartInterface : equationPartsList){
            devString.append(equationPartInterface.getDerivativeString());
        }
        // Remove the '+' at the start of the equation
        if(devString.charAt(0)=='+') devString.deleteCharAt(0);
        return devString.toString();
    }

    /**
     * toString method for the object of the class
     * @return
     */
    @Override
    public String toString() {
        StringBuffer equationBuffer = new StringBuffer("");
        for(EquationPartInterface eqP : equationPartsList ){
            equationBuffer.append(eqP.toString());
        }
        if(equationBuffer.charAt(0) == '+') equationBuffer.deleteCharAt(0);
        return equationBuffer.toString();
    }


}
