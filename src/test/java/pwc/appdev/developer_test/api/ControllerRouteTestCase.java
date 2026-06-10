package pwc.appdev.developer_test.api;

import org.springframework.http.HttpStatus;

record ControllerRouteTestCase(
    String name,
    String origin,
    String destination,
    HttpStatus expectedStatus,
    String expectedBody) {

  @SuppressWarnings("NullableProblems")
  @Override
  public String toString() {
    return name;
  }
}
