package org.example;

public class addCaculator {
    public int addNumbers(int[] number){
        int sum = 0;
        for(int eachNumber : number){
            if (eachNumber > 0 && eachNumber<1001){
                sum += eachNumber;
            }
        }
    return sum;
    }
}
