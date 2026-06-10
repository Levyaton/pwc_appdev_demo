package pwc.appdev.developer_test.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
class LandRouteControllerIntegrationTest {

  @Autowired private MockMvc mockMvc;

  static Stream<ControllerRouteTestCase> routingScenarios() {
    return Stream.of(
        new ControllerRouteTestCase(
            "Standard Pathing Happy Day",
            "CZE",
            "iTa",
            HttpStatus.OK,
            "{\"route\":[\"CZE\",\"AUT\",\"ITA\"]}"),
        new ControllerRouteTestCase(
            "Unknown country code",
            "BAD_ORIGIN",
            "ITA",
            HttpStatus.BAD_REQUEST,
            "Unknown country code: BAD_ORIGIN"),
        new ControllerRouteTestCase(
            "No path exists",
            "CZE",
            "USA",
            HttpStatus.BAD_REQUEST,
            "No land route exists between CZE and USA"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("routingScenarios")
  void getLandRoute(ControllerRouteTestCase scenario) throws Exception {
    ResultActions result =
        mockMvc.perform(
            get("/routing/{origin}/{destination}", scenario.origin(), scenario.destination()));

    result.andExpect(status().is(scenario.expectedStatus().value()));

    if (scenario.expectedStatus() == HttpStatus.OK) {
      result.andExpect(content().json(scenario.expectedBody()));
    } else {
      result.andExpect(jsonPath("$.detail").value(scenario.expectedBody()));
    }
  }
}
