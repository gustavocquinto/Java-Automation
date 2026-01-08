package org.quinto.clients;
import static io.restassured.RestAssured.*;
import io.restassured.response.ValidatableResponse;

public class ProductClient {

    public ValidatableResponse getProducts(){
            return given().
                    when().
                    get("https://dummyjson.com/products").
                    then();
    }

    public ValidatableResponse getProductById(String product_id){
        return given().
                when().
                get("https://dummyjson.com/products/"+product_id).
                then().log().all();
    }
}
