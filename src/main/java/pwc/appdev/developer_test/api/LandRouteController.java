package pwc.appdev.developer_test.api;

import java.util.Locale;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import pwc.appdev.developer_test.api.response.RouteResponse;
import pwc.appdev.developer_test.service.LandGraphService;

@RestController
public class LandRouteController {

  private final LandGraphService landGraphService;

  public LandRouteController(LandGraphService landGraphService) {
    this.landGraphService = landGraphService;
  }

  /**
   * Returns the shortest land route between two countries by fewest border crossings. Country codes
   * are case-insensitive and normalised to upper case before routing.
   *
   * @param origin the ISO 3166-1 alpha-3 code of the origin country (case-insensitive)
   * @param destination the ISO 3166-1 alpha-3 code of the destination country (case-insensitive)
   * @return a {@link RouteResponse} containing the ordered list of country codes along the route
   */
  @GetMapping("/routing/{origin}/{destination}")
  public RouteResponse getLandRoute(
      @PathVariable String origin, @PathVariable String destination) {
    return new RouteResponse(
        landGraphService.findShortestLandRoute(
            origin.toUpperCase(Locale.ROOT), destination.toUpperCase(Locale.ROOT)));
  }
}
