package dcevm_tests_mockito_spring;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class JbrDcevmMockitoSpringAppTest {
    @MockitoSpyBean
    private SimpleController simpleController;

    @Autowired
    private WebApplicationContext context;

    @Test
    void contextLoads() {
    }

    @Test
    void testMultipleRedefinitions() {
        Mockito.mock(SimpleController.class); // always works
    }
}
