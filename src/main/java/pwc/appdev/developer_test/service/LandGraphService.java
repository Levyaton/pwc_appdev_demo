package pwc.appdev.developer_test.service;

import java.util.List;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.springframework.stereotype.Service;

@Service
public class LandGraphService {

  private final SimpleGraph<String, DefaultEdge> landGraph;

  public LandGraphService(SimpleGraph<String, DefaultEdge> landGraph) {
    this.landGraph = landGraph;
  }

  /**
   * Finds the shortest land route between two countries by fewest border crossings using BFS.
   *
   * @param origin the ISO 3166-1 alpha-3 code for the origin country
   * @param destination the ISO 3166-1 alpha-3 code for the destination country
   * @return an ordered list of country codes from origin to destination
   * @throws UnknownCountryException if either country code does not exist in the graph
   * @throws NoLandRouteException if no land-border path connects origin to destination
   */
  public List<String> findShortestLandRoute(String origin, String destination) {
    if (!landGraph.containsVertex(origin)) {
      throw new UnknownCountryException("Unknown country code: " + origin);
    }
    if (!landGraph.containsVertex(destination)) {
      throw new UnknownCountryException("Unknown country code: " + destination);
    }
    var path = new BFSShortestPath<>(landGraph).getPath(origin, destination);
    if (path == null) {
      throw new NoLandRouteException(
          "No land route exists between " + origin + " and " + destination);
    }
    return path.getVertexList();
  }
}
