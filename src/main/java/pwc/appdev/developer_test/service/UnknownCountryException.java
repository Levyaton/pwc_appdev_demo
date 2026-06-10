package pwc.appdev.developer_test.service;

/** Thrown when a supplied country code does not exist in the land-border graph. */
public class UnknownCountryException extends RuntimeException {

  public UnknownCountryException(String message) {
    super(message);
  }
}
