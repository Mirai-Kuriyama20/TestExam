package org.example;

public class addCount {
    public int add(int[] number){
        int sum = 0;
        for(int total : number){
            if(total>0 && total <1001){
                sum += total;
            }
        }
    return sum;
    }
}
