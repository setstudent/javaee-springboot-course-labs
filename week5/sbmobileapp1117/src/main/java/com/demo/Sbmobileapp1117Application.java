package com.demo;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.demo.model.App;
import com.demo.model.Mobile;
import com.demo.model.MobileRepository;

@SpringBootApplication
public class Sbmobileapp1117Application implements CommandLineRunner {
	@Autowired
	MobileRepository mobileRepo;
	
	public static void main(String[] args) {
		SpringApplication.run(Sbmobileapp1117Application.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
	   System.out.println("MobileController executed");
	   App a1=new App();
	   App a2=new App();
	   a1.setId(1L); a1.setAppName("Gemini");a1.setAppSize(BigInteger.valueOf(9000L));
	   a2.setId(2L); a2.setAppName("Chrome");a2.setAppSize(BigInteger.valueOf(7000L));
	   
	   List<App> apps=List.of(a1,a2);
	   
       Mobile m1=new Mobile();
       m1.setApps(apps);
       m1.setId(10L);
       m1.setMobileCompany("Goole Inc.,");
       m1.setMobileName("Google Pixel 10");
       a1.setMobile(m1);
       a2.setMobile(m1);
       mobileRepo.save(m1);
	}
}
