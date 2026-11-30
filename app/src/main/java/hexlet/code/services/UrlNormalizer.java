package hexlet.code.services;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Optional;

public class UrlNormalizer {

  public Optional<String> normalize(String input) {
    if (input == null || input.isBlank()) {
      return Optional.empty();
    }

    try {
      URL url = new URI(input).toURL();

      if (url.getHost() == null
          || url.getHost().isBlank()
          || (!url.getProtocol().equals("http") && !url.getProtocol().equals("https"))) {
        return Optional.empty();
      }

      String name = url.getProtocol() + "://" + url.getHost();

      if (url.getPort() != -1) {
        name += ":" + url.getPort();
      }

      return Optional.of(name);
    } catch (URISyntaxException | MalformedURLException | IllegalArgumentException e) {
      return Optional.empty();
    }
  }
}
