package hexlet.code.services;

import hexlet.code.dto.UrlWithLastCheck;
import hexlet.code.models.Url;
import hexlet.code.models.UrlCheck;
import hexlet.code.repositories.UrlCheckRepository;
import hexlet.code.repositories.UrlRepository;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UrlService {

  private final UrlRepository urlRepository;
  private final UrlCheckRepository urlCheckRepository;

  public UrlService(UrlRepository urlRepository, UrlCheckRepository urlCheckRepository) {
    this.urlRepository = urlRepository;
    this.urlCheckRepository = urlCheckRepository;
  }

  public List<UrlWithLastCheck> findAllWithLastCheck() throws SQLException {
    List<Url> urls = urlRepository.findAll();

    Map<Long, UrlCheck> latestChecks =
        urlCheckRepository.findLatestByUrlIds().stream()
            .collect(Collectors.toMap(UrlCheck::getUrlId, Function.identity()));

    return urls.stream()
        .map(
            url -> {
              UrlCheck check = latestChecks.get(url.getId());

              return new UrlWithLastCheck(
                  url,
                  check != null ? check.getStatusCode() : null,
                  check != null ? check.getCreatedAt() : null);
            })
        .toList();
  }
}
