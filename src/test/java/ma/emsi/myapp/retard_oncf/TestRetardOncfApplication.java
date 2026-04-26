package ma.emsi.myapp.retard_oncf;

import org.springframework.boot.SpringApplication;

public class TestRetardOncfApplication {

	public static void main(String[] args) {
		SpringApplication.from(RetardOncfApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
