package org.example;

public class CheckYear {
    public boolean checkYear(int years){
        if(years<1 || years > 9999 ){
            throw new IllegalArgumentException("nam khong the tu 1 den 9999");
        }
        return years % 4 == 0;
    }
    }

