package study.til2026;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import study.dataStructure.ArrayPractice;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Til2026Application {

    public static void main(String[] args) {
    }

}
