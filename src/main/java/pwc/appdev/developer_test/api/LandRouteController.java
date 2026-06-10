package pwc.appdev.developer_test.api;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import pwc.appdev.developer_test.api.response.RouteResponse;

@RestController
public class LandRouteController {

  /**
   * Returns a hardcoded stub land route. The path variables are accepted but not yet used; this
   * endpoint exists to establish the API contract so consumers can integrate against a stable
   * response shape before routing logic is wired in.
   *
   * @param origin the ISO 3166-1 alpha-3 code of the origin country
   * @param destination the ISO 3166-1 alpha-3 code of the destination country
   * @return a {@link RouteResponse} containing a fixed stub route
   */
  @GetMapping("/routing/{origin}/{destination}")
  public RouteResponse getLandRoute(
      @PathVariable String origin, @PathVariable String destination) {
    return new RouteResponse(List.of("CZE", "AUT", "ITA"));
  }
}
