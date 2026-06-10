package pwc.appdev.developer_test.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pwc.appdev.developer_test.service.LandGraphService;
import pwc.appdev.developer_test.service.NoLandRouteException;
import pwc.appdev.developer_test.service.UnknownCountryException;

@WebMvcTest(LandRouteController.class)
class RoutingExceptionHandlerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private LandGraphService landGraphService;

  record ExceptionHandlerTestCase(
      String name, RuntimeException thrownException, String expectedDetail) {
    @SuppressWarnings("NullableProblems")
    @Override
    public String toString() {
      return name;
    }
  }

  static Stream<ExceptionHandlerTestCase> exceptionScenarios() {
    return Stream.of(
        new ExceptionHandlerTestCase(
            "Unknown country code",
            new UnknownCountryException("Unknown country code: BAD"),
            "Unknown country code: BAD"),
        new ExceptionHandlerTestCase(
            "No path exists",
            new NoLandRouteException("No land route exists between CZE and USA"),
            "No land route exists between CZE and USA"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("exceptionScenarios")
  void exceptionMapsTo400WithDetail(ExceptionHandlerTestCase testCase) throws Exception {
    when(landGraphService.findShortestLandRoute(any(), any()))
        .thenThrow(testCase.thrownException());

    mockMvc
        .perform(get("/routing/CZE/ITA"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.detail").value(testCase.expectedDetail()));
  }
}
