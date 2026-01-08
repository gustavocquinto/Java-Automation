package org.quinto.tests.contract;

import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;
import org.quinto.clients.ProductClient;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import java.util.concurrent.ThreadLocalRandom;

public class ProductsContract {

    @Test
    public void SearchProductsContract(){
        ProductClient client = new ProductClient();

        ValidatableResponse ProductResponse = client.getProducts();

        ProductResponse.statusCode(200).body(matchesJsonSchemaInClasspath("schemas/products-schema.json"));
    }

    @Test

    public void SearchProductByIDContract(){
        ProductClient client = new ProductClient();

        int randomId = ThreadLocalRandom.current().nextInt(1, 31);
        ValidatableResponse ProductResponse = client.getProductById(Integer.toString(randomId));

        ProductResponse.statusCode(200).body(matchesJsonSchemaInClasspath("schemas/product-schema.json"));
    }

}
