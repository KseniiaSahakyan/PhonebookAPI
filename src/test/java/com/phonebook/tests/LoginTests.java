package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.AuthRequestDto;
import com.phonebook.dto.AuthResponseDto;
import com.phonebook.dto.ErrorDto;
import io.restassured.http.ContentType;
import io.restassured.specification.Argument;
import org.hamcrest.Matcher;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class LoginTests extends TestBase {

    AuthRequestDto auth = AuthRequestDto.builder()
            .username("pochtaks@gmail.com")
            .password("Pochtaks$123")
            .build();

    @Test
    public void loginSeccessTest() {

        AuthResponseDto token = given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post("user/login/usernamepassword")
                .then()
                .assertThat().statusCode(200)
                .extract().response().as(AuthResponseDto.class);
        System.out.println(token.getToken());
    }

    @Test
    public void loginSuccessTest2() {
        String token = given()
                .contentType(ContentType.JSON)
                .body(auth)
                .post("user/login/usernamepassword")
                .then()
                .assertThat().statusCode(200)
                .extract().path("token");
        System.out.println(token);
    }

//    Assert from TestNG
    @Test
    public void loginWithWrongPassword() {
        ErrorDto errorDto = given()
                .body(AuthRequestDto.builder()
                        .username("pochtaks@gmail.com")
                        .password("pochtaks$123")
                        .build())
                .contentType(ContentType.JSON)
                .when()
                .post("user/login/usernamepassword")
                .then()
                .assertThat().statusCode(401)
                .extract().response().as(ErrorDto.class);

        Assert.assertEquals(errorDto.getError(),"Unauthorized");
//        System.out.println(errorDto.getError() + " *** " + errorDto.getMessage());
    }

//    assert from RestAssured
    @Test
    public void loginWithWrongPasswordTest2() {
        given()
                .body(AuthRequestDto.builder()
                        .username("pochtaks@gmail.com")
                        .password("pochtaks$123")
                        .build())
                .contentType(ContentType.JSON)
                .when()
                .post("user/login/usernamepassword")
                .then()
                .assertThat().statusCode(401)
                .assertThat().body("message",equalTo("Login or Password incorrect"));
    }


}

//eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoicG9jaHRha3NAZ21haWwuY29tIiwiaXNzIjoiUmVndWxhaXQiLCJleHAiOjE3NTc1NzIzOTAsImlhdCI6MTc1Njk3MjM5MH0.JC4qOCuaCEz10QgxF1liw8EJhOKF9zRvVSSYthppKPs
