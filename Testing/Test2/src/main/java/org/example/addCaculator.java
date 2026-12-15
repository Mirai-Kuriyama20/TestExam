package org.example;

public class addCaculator {
    public int add(int[] numbers){
        if(numbers == null){
            throw new IllegalArgumentException("so khong duoc de rong");
        }
        int sum =0;
        for(int total : numbers){
            if(total >0 && total <1001){
                sum+=total;
            }
        }
    return sum;
    }
}
