package pwc.appdev.developer_test.service;

/** Thrown when no land-border route exists between the requested origin and destination. */
public class NoLandRouteException extends RuntimeException {

  public NoLandRouteException(String message) {
    super(message);
  }
}
