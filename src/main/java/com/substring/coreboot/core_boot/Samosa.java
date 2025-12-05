package com.substring.coreboot.core_boot;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component("mySamosa")
public class Samosa implements InitializingBean, DisposableBean {

    @Autowired
    private Chutney chutney;
    private LocalDate localDate;
    private Scanner scanner;
    public Samosa(){
        System.out.println("samosa is created");
    }

    @Override
    public void afterPropertiesSet() throws Exception {

        this.localDate=LocalDate.now();
        System.out.println("date is"+localDate);
        scanner=new Scanner(System.in);
        System.out.println("Enter number of chutney you want ");
        int num=scanner.nextInt();
        System.out.println(chutney.packet(1)+" chutney packet given to you");
    }

    @Override
    public void destroy() throws Exception {

    }
}
