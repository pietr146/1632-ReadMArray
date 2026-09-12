package edu.umn.d.cs1632;

import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.parseInt;

class MArray_copy {
    // ArrayList<Feature> featureList;
    // ArrayList<ArrayList<DataItem>> data;
    private MArray_copy() {}
    public MArray_copy(String fileName) {
        try {
            FileReader filereader = new FileReader(fileName);
            CSVReader csvReader = new CSVReader(filereader);
            List<String[]> allData = csvReader.readAll();
            ArrayList<ArrayList<Value>> theData = new ArrayList<>();

            for (String[] row : allData) {
                ArrayList<Value> rowA = new ArrayList<>();
                for (String cell : row) {

                    //Check if is an int
                    try{
                        int newInt = Integer.valueOf(cell);
                        rowA.add(new IntValue(newInt));

                    }catch(Exception e){
                        //If not int check if double
                        try{
                            double newDouble = Double.valueOf(cell);
                            rowA.add(new DoubleValue(newDouble));

                        }catch(Exception e1){
                            //If neither int nor double make StringValue
                            rowA.add(new StringValue(cell));
                        }
                    }

                    System.out.print(cell + "\t");
                }
                theData.add(rowA);
                System.out.println();
            }
            System.out.println(theData);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
