package com.automation.exercise.productinfo;


import com.automation.exercise.constant.EndPoints;
import net.serenitybdd.annotations.Step;

import static io.restassured.RestAssured.given;

public class SearchDetailSteps {

    @Step
    public String searchProduct() {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", "tshirt")
                .when()
                .post(EndPoints.POST_SEARCH_PRODUCTS)
                .then().log().all()
                .extract().asString();
    }


    @Step
    public String searchProductWithoutParams() {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post(EndPoints.POST_SEARCH_PRODUCTS)
                .then().log().all()
                .extract().asString();
    }

}
