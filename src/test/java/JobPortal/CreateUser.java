package JobPortal;

import io.restassured.RestAssured;
import payload.POJO.JobPortal.JobPortalCreateUser;

import static io.restassured.RestAssured.given;

public class CreateUser {

    public static void main(String[] args) {

        RestAssured.baseURI = "http://localhost:9897/";

        JobPortalCreateUser resp = given().log().all()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"experience\": [\n" +
                        "    \"3+ years in manual and automation testing\",\n" +
                        "    \"Hands-on experience with Selenium WebDriver and Java\",\n" +
                        "    \"Experience in API testing using Postman and Rest Assured\",\n" +
                        "    \"Good knowledge of TestNG, Maven and Jenkins CI/CD\"\n" +
                        "  ],\n" +
                        "  \"jobDescription\": \"We are looking for a QA Automation Engineer to design, build and maintain automated test suites for our web and API platforms. You will work closely with developers and product owners in an Agile team, write test plans and test cases, log defects in Jira, and help improve release quality.\",\n" +
                        "  \"jobId\": 10452,\n" +
                        "  \"jobTitle\": \"QA Automation Engineer\",\n" +
                        "  \"project\": [\n" +
                        "    {\n" +
                        "      \"projectName\": \"E-Commerce Web Portal\",\n" +
                        "      \"technology\": [\n" +
                        "        \"Java\",\n" +
                        "        \"Selenium WebDriver\",\n" +
                        "        \"TestNG\",\n" +
                        "        \"Maven\",\n" +
                        "        \"Jenkins\"\n" +
                        "      ]\n" +
                        "    },\n" +
                        "    {\n" +
                        "      \"projectName\": \"Banking REST API Suite\",\n" +
                        "      \"technology\": [\n" +
                        "        \"Rest Assured\",\n" +
                        "        \"Postman\",\n" +
                        "        \"JSON Schema Validation\",\n" +
                        "        \"Git\"\n" +
                        "      ]\n" +
                        "    },\n" +
                        "    {\n" +
                        "      \"projectName\": \"Insurance Claims Dashboard\",\n" +
                        "      \"technology\": [\n" +
                        "        \"Playwright\",\n" +
                        "        \"JavaScript\",\n" +
                        "        \"Cucumber\",\n" +
                        "        \"GitHub Actions\"\n" +
                        "      ]\n" +
                        "    }\n" +
                        "  ]\n" +
                        "}")

                .when().post("/normal/webapi/add")
                .then().log().all().statusCode(201).extract().as(JobPortalCreateUser.class);


        System.out.println(resp.getJobTitle());

        System.out.println(resp.getProject().get(0).getTechnology().get(1));




    }
}
