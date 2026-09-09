package edu.umn.d.cs1632;

public class IntValue extends Value {
    public IntValue(int intValue) {
        this.intValue = intValue;
    }

    public int getIntValue() {
        return intValue;
    }

    public void setIntValue(int intValue) {
        this.intValue = intValue;
    }

    private int intValue;

    @Override
    public String toString(){
        return String.valueOf(intValue);
    }

    @Override
    String getType() {
        return "Int";
    }
}