package service;

import com.threadpilot.insurance.service.Insurance;
import com.threadpilot.insurance.service.ServiceInsurance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class ServiceInsuranceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ServiceInsurance serviceInsurance;

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(serviceInsurance, "carInsuranceEnabled", true);
        ReflectionTestUtils.setField(serviceInsurance, "allowedUsers", "123");
        ReflectionTestUtils.setField(serviceInsurance, "discountEnabled", true);
        ReflectionTestUtils.setField(serviceInsurance, "discountAllowedUsers", "123");
        ReflectionTestUtils.setField(serviceInsurance, "discountPercentage", 10);
    }

    @Test
    void shouldNotReturnCarInsuranceWhenToggleDisabled() {

        ReflectionTestUtils.setField(serviceInsurance, "carInsuranceEnabled", false);

        List<Insurance> result = serviceInsurance.getInsurances("123");

        assertEquals(2, result.size());
    }

    @Test
    void shouldApplyDiscountForAllowedUser() {

        when(restTemplate.getForObject(anyString(), eq(Object.class)))
                .thenReturn(new Object());

        List<Insurance> result = serviceInsurance.getInsurances("123");

        Insurance carInsurance = result.get(2);

        assertEquals(27.0, carInsurance.getPremium());
    }

    @Test
    void shouldNotApplyDiscountForNonAllowedUser() {

        when(restTemplate.getForObject(anyString(), eq(Object.class)))
                .thenReturn(new Object());

        List<Insurance> result = serviceInsurance.getInsurances("999");

        assertEquals(2, result.size());
    }
}