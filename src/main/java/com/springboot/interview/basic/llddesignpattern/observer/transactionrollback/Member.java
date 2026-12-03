package com.springboot.interview.basic.llddesignpattern.observer.transactionrollback;

public class Member implements Observer{

    private String orderId;
    private String teamName;

    public Member(String orderId, String teamName){
        this.orderId=orderId;
        this.teamName=teamName;
    }

    @Override
    public void update(String  orderStatus) {
        System.out.println("Order id"+orderId+ " | Team |"+teamName +"| order Status |"+orderStatus+" |  start processing....|");
    }
}
