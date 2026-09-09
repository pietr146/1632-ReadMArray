package edu.umn.d.cs1632;

public class StringValue extends Value{
    public StringValue(String stringValue) {
        this.stringValue = stringValue;
    }

    public String getStringValue() {
        return stringValue;
    }

    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

    private String stringValue;
    @Override
    public String toString(){
        return stringValue;
    }

    @Override
    String getType() {
        return "String";
    }
}