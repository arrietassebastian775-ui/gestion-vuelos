package com.example;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;

public class App {
    public static void main(String[] args) {
    	Vuelo vuelo1 = new Vuelo(
    			"Madrid",
    			120,
    			LocalDate.of(2026, Month.MAY, 20),
    			LocalTime.of(10, 30),
    			LocalDate.of(2026, Month.MAY, 20),
    			LocalTime.of(12, 00),
    			3);
    	
    	Vuelo vuelo2 = new Vuelo(
    			"Paris",
    			200,
    			LocalDate.of(2026, Month.MAY, 21),
    			LocalTime.of(9, 00),
    			LocalDate.of(2026, Month.MAY, 21),
    			LocalTime.of(11, 15),
    			3);
    	
    	System.out.println(vuelo1);
    	System.out.println(vuelo2);
    }
}
