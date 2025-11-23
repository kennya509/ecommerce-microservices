package org.acme;

import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import java.util.List;

@RegisterRestClient(configKey = "product-api") // Назва для налаштувань
@AccessToken // <--- ЦЯ МАГІЯ ПЕРЕДАЄ ТОКЕН ДАЛІ
@Path("/products") // Шлях до контролера в product-service (перевір, чи він такий!)
public interface ProductClient {

    @GET
    List<Product> getProducts();
}