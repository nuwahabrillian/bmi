

package vu.bmi;
import java.util.Scanner;

public class BMi {
    public static void main(String[] args) {
     
     Scanner input =new Scanner(System.in);
     
     System.out.println("====bmi=====");
     System .out.println("Enter your weight(in kg)");
     double weight =input.nextDouble();
     
     System.out.print("Enter your height(in meters)");
     double height=input.nextDouble();
     
     
     double bmi=weight/(height*height);
     
     String interpretation;
     if(bmi<18.5){
         interpretation="underweight";
         
     }
     else if(bmi<25.0){
         interpretation="Normal";
     }
     else if(bmi<30){
         interpretation="Overweight";
     }
     else {
         interpretation="Obese";
     }
     System.out.println("your bmi is :+bmi");
     System.out.println("interpretation:"+interpretation);
    
    input.close();
    }
    }
