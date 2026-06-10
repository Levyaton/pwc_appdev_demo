package pwc.appdev.developer_test.service.config;

import java.io.IOException;
import java.util.List;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import pwc.appdev.developer_test.service.dto.Country;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class LandGraphConfig {

  /**
   * Builds an undirected graph of countries connected by shared land borders, loaded from the
   * bundled {@code countries.json} resource.
   *
   * @param objectMapper Jackson mapper used to deserialise the JSON file
   * @param countriesJson classpath resource containing country data in REST Countries format
   * @return a {@link SimpleGraph} where each vertex is a CCA3 country code and each edge represents
   *     a shared land border
   * @throws IOException if the resource cannot be read
   */
  @Bean
  SimpleGraph<String, DefaultEdge> landGraph(
      ObjectMapper objectMapper, @Value("classpath:countries.json") Resource countriesJson)
      throws IOException {

    List<Country> countries =
        objectMapper.readValue(
            countriesJson.getInputStream(),
            objectMapper.getTypeFactory().constructCollectionType(List.class, Country.class));
    SimpleGraph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);

    countries.forEach(
        country -> {
          graph.addVertex(country.cca3());

          country
              .borders()
              .forEach(border -> Graphs.addEdgeWithVertices(graph, country.cca3(), border));
        });
    return graph;
  }
}
