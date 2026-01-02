package com.automation.exercise.productinfo;

import com.automation.exercise.constant.EndPoints;
import com.automation.exercise.model.LoginPojo;
import io.restassured.http.ContentType;
import net.serenitybdd.annotations.Step;

import static io.restassured.RestAssured.given;

public class UserLoginSteps {
    @Step
    public String userLogin() {
        LoginPojo loginPojo = new LoginPojo();
        loginPojo.setEmail("xB4fPTest@test.com");
        loginPojo.setPassword("Lnarendra@143");
        return given()
                .contentType(ContentType.URLENC)
                .formParams("email", loginPojo.getEmail(),
                        "password", loginPojo.getPassword())
                .when()
                .post(EndPoints.VERIFY_LOGIN)
                .then().log().all().extract().asString();
    }

    @Step
    public String userLoginWithoutEmail() {
        LoginPojo loginPojo = new LoginPojo();
        loginPojo.setEmail("xB4fPTest@test.com");
        loginPojo.setPassword("Lnarendra@143");
        return given()
                .contentType(ContentType.URLENC)
                .formParam("password", loginPojo.getPassword())
                .when()
                .post(EndPoints.VERIFY_LOGIN)
                .then().log().all().extract().asString();
    }

    @Step
    public String userDeleteRequest() {
        return given()
                .when()
                .delete(EndPoints.VERIFY_LOGIN)
                .then().log().all().extract().asString();
    }

    @Step
    public String invalidUserLogin() {
        LoginPojo loginPojo = new LoginPojo();
        loginPojo.setEmail("xB4fPTes@test.com");
        loginPojo.setPassword("Lnarendra@143");
        return given()
                .contentType(ContentType.URLENC)
                .formParams("email", loginPojo.getEmail(),
                        "password", loginPojo.getPassword())
                .when()
                .post(EndPoints.VERIFY_LOGIN)
                .then().log().all().extract().asString();
    }

}
