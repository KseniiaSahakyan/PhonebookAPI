package com.phonebook.tests;

import com.phonebook.core.TestBase;
import com.phonebook.dto.ContactDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.contactDto;
import static io.restassured.RestAssured.given;

public class ModifyContactTests extends TestBase {

    String id;
    ContactDto updated;


    @BeforeMethod
    public void preRequest() {

        id = given()
                .contentType(ContentType.JSON)
                .body(contactDto)
                .header(AUTH, TOKEN)
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(200)
                .extract().path("id");

        updated = ContactDto.builder()
                .id(id)
                .name("Kristina")
                .lastName("Kan")
                .email("ken@gm.com")
                .phone("1234567890")
                .address("Moscow")
                .description("goalkeeper")
                .build();
    }

    @Test
    public void modifyContactSuccessTest() {

        String message = given()
                .header(AUTH, TOKEN)
                .contentType(ContentType.JSON)
                .body(updated)
                .when()
                .put("contacts/" + id)
                .then()
                .assertThat().statusCode(200)
                .extract().path("message");
        System.out.println(message);

    }
}
