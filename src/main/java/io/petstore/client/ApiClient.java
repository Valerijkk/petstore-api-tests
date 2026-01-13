package io.petstore.client;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.PrintStream;

public class ApiClient {
    private final RequestSpecification spec;

    public ApiClient(String baseUrl, boolean httpDebug, PrintStream logStream) {
        RequestSpecBuilder b = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setRelaxedHTTPSValidation()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON);

        if (httpDebug) {
            b.addFilter(new RequestLoggingFilter(LogDetail.ALL, logStream))
             .addFilter(new ResponseLoggingFilter(LogDetail.ALL, logStream));
        }

        this.spec = b.build();
    }

    public RequestSpecification spec() {
        return spec;
    }
}
