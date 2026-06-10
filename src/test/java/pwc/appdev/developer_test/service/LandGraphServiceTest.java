package pwc.appdev.developer_test.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LandGraphServiceTest {

  private static final SimpleGraph<String, DefaultEdge> GRAPH = buildTestGraph();
  private final LandGraphService service = new LandGraphService(GRAPH);

  private static SimpleGraph<String, DefaultEdge> buildTestGraph() {
    SimpleGraph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
    // European cluster: CZE - AUT - ITA
    Graphs.addEdgeWithVertices(graph, "CZE", "AUT");
    Graphs.addEdgeWithVertices(graph, "AUT", "ITA");
    // North American cluster: valid country codes but disconnected from Europe
    Graphs.addEdgeWithVertices(graph, "USA", "CAN");
    Graphs.addEdgeWithVertices(graph, "USA", "MEX");
    return graph;
  }

  static Stream<ServiceRouteTestCase> routeScenarios() {
    return Stream.of(
        new ServiceRouteTestCase(
            "Standard Pathing Happy Day", "CZE", "ITA", List.of("CZE", "AUT", "ITA"), null),
        new ServiceRouteTestCase(
            "Origin and Destination is the Same", "CZE", "CZE", List.of("CZE"), null),
        new ServiceRouteTestCase("No path exists", "CZE", "USA", null, NoLandRouteException.class),
        new ServiceRouteTestCase(
            "Bad origin input", "BAD_ORIGIN", "ITA", null, UnknownCountryException.class),
        new ServiceRouteTestCase(
            "Bad destination input", "CZE", "BAD_DESTINATION", null, UnknownCountryException.class));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("routeScenarios")
  void findShortestLandRoute(ServiceRouteTestCase testCase) {
    if (testCase.expectedException() != null) {
      assertThrows(
          testCase.expectedException(),
          () -> service.findShortestLandRoute(testCase.origin(), testCase.destination()));
    } else {
      assertEquals(
          testCase.expectedRoute(),
          service.findShortestLandRoute(testCase.origin(), testCase.destination()));
    }
  }
}
