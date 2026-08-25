package org.dreamorbit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages = {"org.dreamorbit"})
public class AppConfig {

//    @Bean(name = "emp")
//    public Employee getEmployee(){
//        Employee emp = new Employee();
//        emp.setId(1);
//        emp.setName("Pavan");
//        AppConfig a = new AppConfig();
//        emp.setCompany(a.getCompany());
//
//        return emp;
//    }
//
//    @Bean
//    public Company getCompany(){
//        Company com = new Company();
//        com.setCompId(11);
//        com.setCompName("Saksoft");
//
//        return com;
//    }

}
