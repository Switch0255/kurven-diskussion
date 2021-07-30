import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeMap;

public class KurvenDisskussion {

    private String equationString;
    private TreeMap<Integer, Double> data;
    private HashSet<Character> variables;
    KurvenDisskussion(String equationString){
        this.equationString = equationString;
        this.data = null;
        this.variables = new HashSet<>();
    }

    private void parseEquation(){
        System.out.println("Equation : " + this.equationString);
        char [] eqArr = this.equationString.toCharArray();
        for(char c : eqArr){
            if(Character.isLetter(c)){
                variables.add(c);
            }
        }
        System.out.println("Vairable : " + variables.toString());
    }

    private void init_data(){

    }

    public static void main(String [] args){
        String eq = "x^2+x";
        KurvenDisskussion kd = new KurvenDisskussion(eq);
        kd.parseEquation();
    }

}
