package org.acme;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.quarkus.security.Authenticated; // <--- Важливо
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response; // <--- Важливо
import java.net.URI;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.util.List;
import java.util.Collections;

@Path("/")
public class UiResource {

    @Inject
    Template home;

    @Inject
    SecurityIdentity identity;

    @Inject
    @RestClient
    ProductClient productClient;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get() {
        List<Product> products = Collections.emptyList();

        if (!identity.isAnonymous()) {
            try {
                products = productClient.getProducts();
            } catch (Exception e) {
                // Ігноруємо помилку, якщо product-service не працює
            }
        }

        return home.data("identity", identity)
                .data("products", products);
    }

    // --- ОСЬ ЦЕЙ МЕТОД ВИПРАВИТЬ ПОМИЛКУ 404 ---
    @GET
    @Path("/login")
    @Authenticated // Ця анотація змушує Quarkus перенаправити тебе на Keycloak
    public Response login() {
        // Коли ти повернешся з Keycloak авторизованим,
        // цей метод просто перекине тебе назад на головну сторінку
        return Response.seeOther(URI.create("/")).build();
    }
}