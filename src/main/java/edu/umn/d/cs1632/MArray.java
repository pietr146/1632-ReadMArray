package edu.umn.d.cs1632;

import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import static edu.umn.d.cs1632.Direction.V;
import static java.lang.Integer.parseInt;

class MArray {
    // ArrayList<Feature> featureList;
    // ArrayList<ArrayList<DataItem>> data;
    ArrayList<ArrayList<Value>> theData = new ArrayList<>();
    private MArray() {}
    public MArray(String fileName) {
        try {
            FileReader filereader = new FileReader(fileName);
            CSVReader csvReader = new CSVReader(filereader);
            List<String[]> allData = csvReader.readAll();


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

    public void Query(Direction direction, int i0, int i1, int i2){

        System.out.println("Query? "+direction+" "+i0+" "+i1+" "+i2);
        if (direction == V){
            ArrayList<Value> list1 = theData.get(i1);
            ArrayList<Value> list2 = theData.get(i2);

            if (list1.get(i0).getClass().equals(list2.get(i0).getClass())){
                System.out.println(list1.get(i0).getType());
            }
            else {
                System.out.println("Multi");
            }

        }
        else{ ArrayList<Value> list0 = theData.get(i0);
            if (list0.get(i1).getClass().equals(list0.get(i2).getClass())){
                System.out.println(list0.get(i1).getType());
            }
            else {
                System.out.println("Multi");
            }


        }
    }
    public void Query(Direction direction, int i0, int i1, int i2, int i3){

        System.out.println("Query? "+direction+" "+i0+" "+i1+" "+i2);
        if (direction == V){
            ArrayList<Value> list1 = theData.get(i1);
            ArrayList<Value> list2 = theData.get(i2);

            if (list1.get(i0).getClass().equals(list2.get(i0).getClass())){
                System.out.println(list1.get(i0).getType());
            }
            else {
                System.out.println("Multi");
            }

        }
        else{ ArrayList<Value> list0 = theData.get(i0);
            if (list0.get(i1).getClass().equals(list0.get(i2).getClass())){
                System.out.println(list0.get(i1).getType());
            }
            else {
                System.out.println("Multi");
            }


        }
    }


}
