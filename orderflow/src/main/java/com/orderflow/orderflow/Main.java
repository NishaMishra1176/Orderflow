package com.orderflow.orderflow;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main (String [] args ){

// create two money object (use String inside Bigdecimal to avoid decimal error)

Money m1 = new Money(new BigDecimal("10.50"), "USD");
Money m2 = new Money (new BigDecimal("20.25"), "USD");

        System.out.println("Total: " + m1.add(m2));
// step 1 create Hasmap

        Map<CustomerKey, Money >wallets  = new HashMap<>();

        //step 2 insert data
        wallets.put(new CustomerKey("rahul@mail.com", "IN"),m1);

        //step 3 Retrieve data using key

        Money found = wallets.get(   new CustomerKey("rahul@mail.com", "IN")
        );


        //step 4 print  retrieved Value

        System.out.println("Found wallet :" +found);

    }



}
