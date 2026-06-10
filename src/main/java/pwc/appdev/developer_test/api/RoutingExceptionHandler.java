package pwc.appdev.developer_test.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pwc.appdev.developer_test.service.NoLandRouteException;
import pwc.appdev.developer_test.service.UnknownCountryException;

@RestControllerAdvice
public class RoutingExceptionHandler {

  /**
   * Maps {@link UnknownCountryException} to a 400 Bad Request response containing an RFC 7807
   * {@link ProblemDetail} whose {@code detail} field carries the exception message.
   *
   * @param ex the exception thrown by the service
   * @return a {@link ProblemDetail} describing the error
   */
  @ExceptionHandler(UnknownCountryException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ProblemDetail handleUnknownCountry(UnknownCountryException ex) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
  }

  /**
   * Maps {@link NoLandRouteException} to a 400 Bad Request response containing an RFC 7807
   * {@link ProblemDetail} whose {@code detail} field carries the exception message.
   *
   * @param ex the exception thrown by the service
   * @return a {@link ProblemDetail} describing the error
   */
  @ExceptionHandler(NoLandRouteException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ProblemDetail handleNoLandRoute(NoLandRouteException ex) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
  }
}
