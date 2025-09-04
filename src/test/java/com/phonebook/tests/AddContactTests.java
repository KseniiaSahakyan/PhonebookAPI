package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.ContactDto;
import com.phonebook.dto.ErrorDto;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.contactDto;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class AddContactTests extends TestBase {

    @Test
    public void addContactSuccessTest() {
//        String message =

        given()
                .contentType(ContentType.JSON)
                .body(contactDto)
                .header(AUTH, TOKEN)
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("message", containsString("Contact was added!"));

//                .extract().path("message");
//        System.out.println(message);
    }

    @Test
    public void addContactWithoutNameTest() {

//        ErrorDto errorDto =
                given()
                .header(AUTH, TOKEN)
                .contentType(ContentType.JSON)
                .body(ContactDto.builder()
                        .lastName("Kan")
                        .email("ken@gm.com")
                        .phone("1234567890")
                        .address("Moscow")
                        .description("goalkeeper")
                        .build())
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(400)
                        .assertThat().body("message.name",equalTo("must not be blank"));
//                .extract().response().as(ErrorDto.class);
//        System.out.println(errorDto.getError() + " *** " + errorDto.getMessage());
    }

    @Test
    public void addContactWithInvalidPhoneTest() {
//        ErrorDto errorDto =
                given()
                .header(AUTH, TOKEN)
                .contentType(ContentType.JSON)
                .body(ContactDto.builder()
                        .name("Oliver")
                        .lastName("Kan")
                        .email("ken@gm.com")
                        .phone("12345670")
                        .address("Moscow")
                        .description("goalkeeper")
                        .build())
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(400)
                .assertThat().body("message.phone",equalTo("Phone number must contain only digits! And length min 10, max 15!"));
//                .extract().response().as(ErrorDto.class);
//        System.out.println(errorDto.getMessage());
    }
}
