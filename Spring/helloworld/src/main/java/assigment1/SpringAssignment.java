package assigment1;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class SpringAssignment {

	public static void main(String[] args) {
		var context = new AnnotationConfigApplicationContext("assigment1");
		Person p1 = context.getBean(Person.class);
		System.out.println(p1.getName());
		p1.getVehicle().setBrand("honda");
		System.out.println(p1.getVehicle().getBrand());

//		System.out.println(p1.getVehicle().getVehicleService().getTyres());
		p1.getVehicle().getVehicleService().startVehicle();
		p1.getVehicle().getVehicleService().playMusic();

//		SpringApplication.run(Person.class, args);
	}

}
