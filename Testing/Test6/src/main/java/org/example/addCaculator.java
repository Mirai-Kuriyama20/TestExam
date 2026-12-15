package org.example;

public class addCaculator {
    public int addCount(int[] numbers){
        int sum = 0;
        for(int total : numbers){
            if(total>0 && total<1001){
                sum += total;
            }
        }
    return sum;
    }
}
