public class EquationPart {

    private char operator;
    private double constant;
    private char variable;
    private double power;

    public EquationPart(String subEquationStr){
        this.operator = subEquationStr.charAt(0);
        this.constant = getConstantFromStr(subEquationStr);
        this.power = getPowerFromStr(subEquationStr);
        if(getVariableFromStr(subEquationStr) == null){
            variable = 'x';
            power = 0;
            String strConst = "";
            for(int i = 1; i < subEquationStr.length(); i++){
                strConst = strConst + subEquationStr.charAt(i);
            }
            constant = Double.parseDouble(strConst);
        }
        else variable = getVariableFromStr(subEquationStr);
    }

    private Character getVariableFromStr(String subEquationStr) {
        int variablePos = 0;
        for(int i = 0; i <subEquationStr.length(); i++){
            if(Character.isLetter(subEquationStr.charAt(i))){
                variablePos = i;
                break;
            }
        }
        if(variablePos == 0){
            return null;
        }
        return subEquationStr.charAt(variablePos);
    }

    private double getPowerFromStr(String subEq){
        boolean powerFound = false;
        String power = "";
        for(int i = 0; i < subEq.length(); i++){
            if(powerFound){
                power = power + subEq.charAt(i);
            }
            if(subEq.charAt(i) == '^'){
                powerFound = true;
            }
        }
        if(power.equals("")) power = "1";
        return Double.parseDouble(power);
    }

    private double getConstantFromStr(String subEq){
        int variablePos = 0;
        boolean variableFound = false;
        String constant = "";
        for (int i = 0; i < subEq.length(); i++){
            if(Character.isLetter(subEq.charAt(i))){
                variableFound = true;
                variablePos = i;
            }
        }
        if(variableFound){
            for(int i = 1; i< variablePos; i++){
                if(Character.isDigit(subEq.charAt(i)) || subEq.charAt(i) == '.') constant = constant + subEq.charAt(i);
            }
        }
        if(constant.equals("")) return 1.0;
        return Double.parseDouble(constant);
    }

    public EquationPart(char operator, double constant, char variable, double power){
        this.operator = operator;
        this.constant = constant;
        this.variable = variable;
        this.power = power;
    }

    public EquationPart(){
        this.operator = '+';
        this.constant = 0;
        this.power = 0;
        this.variable = 'x';
    }

    public void setConstant(double constant) {
        this.constant = constant;
    }

    public double getConstant() {
        return constant;
    }

    public void setOperator(char operator) {
        this.operator = operator;
    }

    public char getOperator() {
        return operator;
    }

    public void setPower(double power) {
        this.power = power;
    }

    public double getPower() {
        return power;
    }

    public void setVariable(char variable) {
        this.variable = variable;
    }

    public char getVariable() {
        return variable;
    }

    public double calculateValue(double varValue){
        if(Character.isLetter(variable)){
            if(operator == '-'){
                return -1 * constant * Math.pow(varValue, power);
            }
            return constant * Math.pow(varValue, power);
        }
        else return constant;
    }

    public String calculateValueStr(double varValue){
        return ""+ calculateValue(varValue);
    }

    public String getDerivative(){
        System.out.println(this.toString());
        return (constant * power) + "" + variable + "^"+(power-1);
    }

    @Override
    public String toString() {
        if(Character.isLetter(variable)) return operator + "" + constant + "*" +variable + "^"+power;
        else return operator + "" + constant;
    }
}
