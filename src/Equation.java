import java.util.ArrayList;

public class Equation implements EquationInterface{
    private String equation;
    private ArrayList <EquationPart> equationPartsList;

    public Equation(String equation){
        if(equation == "" || equation == null) throw new IllegalArgumentException("Emtpy Equation");
        System.out.println(equation);
        this.equation = equation;
        init();
    }

    private void init(){
        char [] eqArr = null;
        if(equation.charAt(0) == '-'){
            eqArr = ("0"+equation+"+0").toCharArray();
        }
        else{
            eqArr = ("0+"+equation+"+0").toCharArray();
        }
        equationPartsList = new ArrayList<>();
        int prev = 0;
        for (int i = 0; i<eqArr.length; i++){
            if (eqArr[i] == '+' || eqArr[i] == '-'){
                if(prev != 0){
                    if(eqArr[i] == '-' && eqArr[i-1]=='^') continue;
                    String subEq = "";
                    for(int j = prev; j < i; j++){
                        subEq = subEq + eqArr[j];
                    }
                    equationPartsList.add(new EquationPart(subEq));
                }
                prev = i;
            }
        }
    }

    @Override
    public String getEquationString() {
        return equation;
    }

    public double calculateValue(double value){
        Double answer = null;
        for(EquationPart eqP : equationPartsList){
            if(answer == null) answer = Double.parseDouble(eqP.calculateValueStr(value));
            else answer = answer + (1 * Double.parseDouble(eqP.calculateValueStr(value)));
        }
        return answer;
    }

    public String getDerivativeString(){
        String equationDerivative = "";
        for(EquationPart eq : equationPartsList){
            String partDerivative = eq.getDerivative();
            if(partDerivative.charAt(0) == '-'){
                equationDerivative = equationDerivative + partDerivative;
            }
            else {
                if(equationDerivative.equals("")) equationDerivative = equationDerivative + partDerivative;
                else equationDerivative = equationDerivative + "+" + partDerivative;
            }

        }
        return equationDerivative;
    }

    @Override
    public String toString() {
        String equation = "";
        for(EquationPart eqP : equationPartsList){
            if(eqP.toString().charAt(0)=='-') equation = equation + eqP.toString();
            else if(eqP.toString().equals("0")) continue;
            else{
                if(equation.equals("")) equation = equation +eqP.toString();
                else equation = equation + "+"+eqP.toString();
            }
        }
        return equation;
    }
}
