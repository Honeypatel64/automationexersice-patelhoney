package com.automation.exercise.productinfo;


import com.automation.exercise.constant.EndPoints;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.RestAssured.given;

public class ProductDetailSteps {

    @Step
    public String getAllProductList(){
      return SerenityRest.
                given()
                .when()
                .get(EndPoints.GET_PRODUCTS_LIST)
                .then().log().all()
                .extract().asString();
    }

    @Step
    public String postProduct(){
       return given()
                .when()
                .post(EndPoints.GET_PRODUCTS_LIST)
                .then().log().all()
                .extract().asString();
    }
}
