package service;

import com.threadpilot.insurance.service.ServiceInsurance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class IntegrationInsuranceTest {

    @Autowired
    private ServiceInsurance serviceInsurance;

    @Test
    void contextLoads() {
        assertNotNull(serviceInsurance);
    }
}