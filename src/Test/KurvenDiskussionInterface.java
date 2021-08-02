package Test;

public interface KurvenDiskussionInterface {

    public String getRootEquationString();
    public String getDerivativeString();
    public String getNullPointString();
    public String getMaximaString();
    public String getMinimaString();
    public double [][] getPlotData(double from, double to, double step);

    public void setEquation(String equationString);
    public void hardreset();
    public void setFromToStep(double from, double to, double step);

    public String kurvendiskussion(double from, double to, double step);

}
