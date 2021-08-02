package Test;

import java.util.ArrayList;

public class Equation implements EquationInterface{

    private String equationString;
    private ArrayList <EquationPartInterface> equationPartsList;

    public Equation(String equationString){
        this.equationString = equationString;
        this.equationPartsList = new ArrayList<>();
        init();
    }

    public void init(){
        char [] equationCharArr = this.equationString.toCharArray();
        int prev = 0;
        StringBuffer partEquation = new StringBuffer("");
        for(int i = 1; i< equationCharArr.length; i++){
            if((equationCharArr[i] == '+' || equationCharArr[i] == '-') && equationCharArr[i-1] != '^'){
                partEquation.delete(0, partEquation.length());
                for(int j = prev; j < i; j++){
                    partEquation.append(equationCharArr[j]);
                }
                equationPartsList.add(new EquationPart(partEquation.toString()));
                prev = i;
            }
        }
        partEquation.delete(0, partEquation.length());
        for(int j = prev; j < equationCharArr.length; j++){
            partEquation.append(equationCharArr[j]);
        }
        equationPartsList.add(new EquationPart(partEquation.toString()));

    }

    @Override
    public String getEquationString() {
        return this.equationString;
    }

    @Override
    public double calculateValue(double varValue) {
        Double totalValue = null;
        for(EquationPartInterface equationPartInterface : equationPartsList){
            totalValue = (totalValue == null) ? equationPartInterface.getValue(varValue) : totalValue + equationPartInterface.getValue(varValue);
        }
        if(totalValue == null) throw new IllegalStateException("Error : Unable to calculate");
        return totalValue;
    }

    @Override
    public String getDerivativeString() {
        StringBuffer devString = new StringBuffer();
        for(EquationPartInterface equationPartInterface : equationPartsList){
            devString.append(equationPartInterface.getDerivativeString());
        }
        if(devString.charAt(0)=='+') devString.deleteCharAt(0);
        return devString.toString();
    }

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
