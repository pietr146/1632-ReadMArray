package edu.umn.d.cs1632;

public class DoubleValue extends Value{
    public DoubleValue(Double doubleValue) {
        this.doubleValue = doubleValue;
    }

    public Double getDoubleValue() {
        return doubleValue;
    }

    public void setDoubleValue(Double doubleValue) {
        this.doubleValue = doubleValue;
    }

    private Double doubleValue;
    @Override
    public String toString(){
        return String.valueOf(doubleValue);
    }

    @Override
    String getType() {
        return "Value";
    }
}