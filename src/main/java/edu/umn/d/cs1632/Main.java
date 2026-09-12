package edu.umn.d.cs1632;

import static edu.umn.d.cs1632.Direction.*;

public class Main {
    public static void main(String[] args) {
        MArray mArray = new MArray("src/data/simple.csv");
        // Put your code for queries here
        mArray.Query(V, 3,2,4);
        mArray.Query(V, 2,2,4);
        mArray.Query(V, 2,2,3);
        mArray.Query(H, 0,1,6);
        mArray.Query(M);
        mArray.Query(3,4,0,1);

        mArray.Query(Q);







    }
}