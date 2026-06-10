package pwc.appdev.developer_test.service;

import java.util.List;

record ServiceRouteTestCase(
    String name,
    String origin,
    String destination,
    List<String> expectedRoute,
    Class<? extends RuntimeException> expectedException) {

  @SuppressWarnings("NullableProblems")
  @Override
  public String toString() {
    return name;
  }
}
