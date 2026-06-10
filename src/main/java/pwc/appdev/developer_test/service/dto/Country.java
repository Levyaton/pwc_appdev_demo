package pwc.appdev.developer_test.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Country(String cca3, List<String> borders) {
  public Country {
    Objects.requireNonNull(cca3, "cca3 must not be null");
    if (borders == null) {
      borders = List.of();
    }
  }
}
