package com.crm.VCare.practice;

import java.util.Random;

public class GEneratingRandomNo {
 public static void main(String[] args) {
	Random r= new Random();
	int value = r.nextInt(20);
	System.out.println(value);
}
}
