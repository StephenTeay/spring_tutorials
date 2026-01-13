package com.teay.greetings;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Visitor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;

    public Visitor(){}
    public Visitor(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
}
