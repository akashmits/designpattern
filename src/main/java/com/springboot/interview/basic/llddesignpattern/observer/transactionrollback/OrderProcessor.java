package com.springboot.interview.basic.llddesignpattern.observer.transactionrollback;

import org.apache.tomcat.util.digester.ObjectCreateRule;

public class OrderProcessor {

    public static void main(String [] arg){
        OrderNotificaitonService orderNotificaitonService =new OrderNotificaitonService();

        orderNotificaitonService.addObserver(new Member("12345","inventory"));
        orderNotificaitonService.addObserver(new Member("12345","funfilment"));
        orderNotificaitonService.addObserver(new Member("12345","fraude"));

        orderNotificaitonService.notifyObservers("PAID");



    }
}
