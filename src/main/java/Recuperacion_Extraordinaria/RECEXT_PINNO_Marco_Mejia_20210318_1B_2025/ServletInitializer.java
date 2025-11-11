package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(RecextPinnoMarcoMejia202103181B2025Application.class);
	}

}
