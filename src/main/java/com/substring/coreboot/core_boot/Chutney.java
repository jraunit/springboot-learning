package com.substring.coreboot.core_boot;

import org.springframework.stereotype.Component;

@Component
public class Chutney {
    public Chutney(){

    }
    public int packet(int num){
        if(num==1){
            return 1;
        }
        else{
            return 0;
        }
    }
}
