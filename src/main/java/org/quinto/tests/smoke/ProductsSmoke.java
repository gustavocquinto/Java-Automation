package org.quinto.tests.smoke;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;
import org.quinto.clients.ProductClient;

import static org.hamcrest.Matchers.*;

public class ProductsSmoke {

    @Test
    public void minimalProductsFields(){
        ProductClient client = new ProductClient();
        ValidatableResponse ProductsResponse = client.getProducts();

        ProductsResponse.statusCode(200)
                        .body("products.id", everyItem(notNullValue()))
                        .body("products.title", everyItem(notNullValue()))
                        .body("products.description", everyItem(notNullValue()))
                        .body("products.price", everyItem(notNullValue()))
                        .body("products.stock", everyItem(greaterThan(0)));
    }
}
