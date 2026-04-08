package ru.gumirov.carmodelclassifier;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import ru.gumirov.carmodelclassifier.service.CarModelPropertyAssignmentService;
import ru.gumirov.carmodelclassifier.service.CarModelPropertyService;
import ru.gumirov.carmodelclassifier.service.CarModelService;
import ru.gumirov.carmodelclassifier.service.CarModelClassificationService;
import ru.gumirov.carmodelclassifier.service.CarPropertyPossibleValueService;
import ru.gumirov.carmodelclassifier.service.CarPropertyService;
import ru.gumirov.carmodelclassifier.service.KnowledgeCompletenessService;

@SpringBootTest(properties = {
    "spring.autoconfigure.exclude="
    + "org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,"
    + "org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration,"
    + "org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration"
})
class CarModelClassifierApplicationTests {

    @MockBean
    private CarModelService carModelService;

    @MockBean
    private CarPropertyService carPropertyService;

    @MockBean
    private CarPropertyPossibleValueService carPropertyPossibleValueService;

    @MockBean
    private CarModelPropertyService carModelPropertyService;

    @MockBean
    private CarModelPropertyAssignmentService carModelPropertyAssignmentService;

    @MockBean
    private CarModelClassificationService carModelClassificationService;

    @MockBean
    private KnowledgeCompletenessService knowledgeCompletenessService;

    @Test
    void contextLoads() {
    }

}
