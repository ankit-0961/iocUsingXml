package com.ioc.iocUsingXML;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ioc.iocUsingXML.impl.IndianAirforce;
import com.ioc.iocUsingXML.impl.IndianArmy;
import com.ioc.iocUsingXML.impl.IndianNavy;

public class App {
  public static void main(String[] args) {
   
   
  IndianArmy ia= new IndianArmy();
  
  IndianAirforce iaf= new IndianAirforce();
  IndianNavy in= new IndianNavy();
  
  ia.addressPM();
  iaf.addressPM();
  in.addressPM();
  }
}
