package config;

import model.Address;
import model.Department;
import model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import service.StudentService;

@Configuration
@ComponentScan(basePackages = "service")
public class Appconfig {

    @Bean
    public Address address(){
        return new Address(164, "HSR", "Bangalore", 560078);
    }

    @Bean
    public Department department(){
        return new Department(101,"CSE", "Simu");
    }

    @Bean
    public Student student(){
        return new Student(101, "Samarth","samarth18@gmail.com",  address(),
                department());
    }

    //@Bean
    public StudentService service(){
        return new StudentService(student());

    }//
}
