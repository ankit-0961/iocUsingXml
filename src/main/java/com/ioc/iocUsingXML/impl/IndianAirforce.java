package com.ioc.iocUsingXML.impl;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ioc.iocUsingXML.gov.PrimeMinister;
import com.ioc.iocUsingXML.services.services;

public class IndianAirforce implements services {

	ApplicationContext ac=new ClassPathXmlApplicationContext("bean.xml");
	
	



@Override
public void addressPM() {
	PrimeMinister p=(PrimeMinister) ac.getBean("pm");	
	System.out.println(p.name);	
	}
}
