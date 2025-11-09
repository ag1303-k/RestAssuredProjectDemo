package com.apiframework.tests;

import com.apiframework.services.UserService;
import com.apiframework.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * SIMPLIFIED UserAPITest - Easy to understand API testing
 *
 * This class contains ONLY 2 test cases:
 * - 1 POSITIVE scenario (Create User - should PASS)
 * - 1 NEGATIVE scenario (Get Non-existent User - should return 404)
 *
 * All test data is directly in the test methods (no external data files)
 * Request and Response bodies are printed to console
 */
public class UserAPITest extends BaseTest {
    private UserService userService;

    @BeforeClass
    public void setUpUserTests() {
        userService = new UserService();
        System.out.println("\n========================================");
        System.out.println("   API TEST SUITE - CRUD OPERATIONS");
        System.out.println("   Total Tests: 4 (3 Positive + 1 Negative)");
        System.out.println("========================================\n");
    }

    // ==================== TEST 1: POSITIVE - CREATE USER ====================

    @Test(priority = 1, description = "POSITIVE - Create a new user successfully")
    public void test01_CreateNewUser() {
        System.out.println("\n>>> TEST 1: CREATE NEW USER (POSITIVE)");

        // STEP 1: Define test data directly here
        String userName = "John Doe";
        String userJob = "QA Engineer";
        int expectedStatusCode = 201;

        ExtentReportManager.logInfo("<b>Test:</b> Create New User");
        ExtentReportManager.logInfo("<b>API Endpoint:</b> POST /users");

        // STEP 2: Create request body using HashMap (simple way)
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", userName);
        requestBody.put("job", userJob);

        System.out.println("\n📤 REQUEST BODY:");
        System.out.println("   {");
        System.out.println("      \"name\": \"" + userName + "\",");
        System.out.println("      \"job\": \"" + userJob + "\"");
        System.out.println("   }");

        String requestBodyStr = "{\n  \"name\": \"" + userName + "\",\n  \"job\": \"" + userJob + "\"\n}";
        ExtentReportManager.logInfo("<pre><b>Request Body:</b>\n" + requestBodyStr + "</pre>");

        // STEP 3: Send the API request (🚀 This line sends the request)
        System.out.println("\n🚀 Sending API request...");
        Response response = userService.createUserWithMap(requestBody);

        // STEP 4: Print response
        System.out.println("\n📥 RESPONSE:");
        System.out.println("   Status Code: " + response.getStatusCode());
        System.out.println("   Response Body:");
        System.out.println(response.getBody().prettyPrint());

        ExtentReportManager.logInfo("<b>Response Status:</b> " + response.getStatusCode());
        ExtentReportManager.logInfo("<pre><b>Response Body:</b>\n" + response.getBody().prettyPrint() + "</pre>");

        // STEP 5: Validate response
        System.out.println("\n🔍 VALIDATIONS:");

        // Validate status code
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code should be " + expectedStatusCode);
        System.out.println("   ✓ Status code is " + expectedStatusCode);

        // Validate response time
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime < 3000, "Response time should be < 3 seconds. Actual: " + responseTime + "ms");
        System.out.println("   ✓ Response time: " + responseTime + "ms (< 3000ms)");

        JsonPath jsonPath = response.jsonPath();
        String createdId = jsonPath.getString("id");
        String responseName = jsonPath.getString("name");
        String responseJob = jsonPath.getString("job");

        Assert.assertNotNull(createdId, "User should have an ID");
        System.out.println("   ✓ User created with ID: " + createdId);

        Assert.assertEquals(responseName, userName, "Name should match");
        System.out.println("   ✓ Name matches: " + responseName);

        Assert.assertEquals(responseJob, userJob, "Job should match");
        System.out.println("   ✓ Job matches: " + responseJob);

        ExtentReportManager.logPass("✅ User '" + userName + "' created successfully with ID: " + createdId);
        System.out.println("\n✅ TEST PASSED!\n");
    }

    // ==================== TEST 2: NEGATIVE - USER NOT FOUND ====================

    @Test(priority = 2, description = "NEGATIVE - Get non-existent user returns 404")
    public void test02_GetNonExistentUser() {
        System.out.println("\n>>> TEST 2: GET NON-EXISTENT USER (NEGATIVE)");

        // STEP 1: Define test data directly here
        int invalidUserId = 999;  // This user doesn't exist
        int expectedStatusCode = 404;  // We EXPECT a failure (404 = Not Found)

        ExtentReportManager.logInfo("<b>Test:</b> Get Non-existent User (NEGATIVE)");
        ExtentReportManager.logInfo("<b>API Endpoint:</b> GET /users/" + invalidUserId);
        ExtentReportManager.logInfo("<b>Expected:</b> 404 Not Found");

        System.out.println("\n📤 REQUEST:");
        System.out.println("   Endpoint: GET /users/" + invalidUserId);
        System.out.println("   (No request body for GET requests)");

        // STEP 2: Send the API request (🚀 This line sends the request)
        System.out.println("\n🚀 Sending API request...");
        Response response = userService.getUserById(invalidUserId);

        // STEP 3: Print response
        System.out.println("\n📥 RESPONSE:");
        System.out.println("   Status Code: " + response.getStatusCode());
        System.out.println("   Response Body:");
        System.out.println(response.getBody().prettyPrint());

        ExtentReportManager.logInfo("<b>Response Status:</b> " + response.getStatusCode());
        ExtentReportManager.logInfo("<pre><b>Response Body:</b>\n" + response.getBody().prettyPrint() + "</pre>");

        // STEP 4: Validate response (In NEGATIVE testing, we EXPECT an error)
        System.out.println("\n🔍 VALIDATIONS:");

        // Validate status code
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code should be " + expectedStatusCode);
        System.out.println("   ✓ Correctly returned 404 (Not Found)");

        // Validate response time
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime < 3000, "Response time should be < 3 seconds. Actual: " + responseTime + "ms");
        System.out.println("   ✓ Response time: " + responseTime + "ms (< 3000ms)");

        System.out.println("   ✓ API properly handles invalid user ID: " + invalidUserId);

        ExtentReportManager.logPass("✅ API correctly returned 404 for non-existent user ID: " + invalidUserId);
        System.out.println("\n✅ TEST PASSED!\n");
    }

    // ==================== TEST 3: POSITIVE - UPDATE USER ====================

    @Test(priority = 3, description = "POSITIVE - Update user successfully")
    public void test03_UpdateUser() {
        System.out.println("\n>>> TEST 3: UPDATE USER (POSITIVE)");

        // STEP 1: Define test data
        int userId = 1;
        String updatedName = "John Updated";
        String updatedJob = "Senior QA Engineer";
        int expectedStatusCode = 200;

        ExtentReportManager.logInfo("<b>Test:</b> Update User");
        ExtentReportManager.logInfo("<b>API Endpoint:</b> PUT /users/" + userId);

        // STEP 2: Create update request body
        Map<String, String> updateBody = new HashMap<>();
        updateBody.put("name", updatedName);
        updateBody.put("job", updatedJob);

        System.out.println("\n📤 REQUEST BODY:");
        System.out.println("   {");
        System.out.println("      \"name\": \"" + updatedName + "\",");
        System.out.println("      \"job\": \"" + updatedJob + "\"");
        System.out.println("   }");

        // STEP 3: Send PUT request
        System.out.println("\n🚀 Sending API request...");
        Response response = userService.updateUserWithMap(userId, updateBody);

        // STEP 4: Print response
        System.out.println("\n📥 RESPONSE:");
        System.out.println("   Status Code: " + response.getStatusCode());
        System.out.println("   Response Body:");
        System.out.println(response.getBody().prettyPrint());

        ExtentReportManager.logInfo("<b>Response Status:</b> " + response.getStatusCode());
        ExtentReportManager.logInfo("<pre><b>Response Body:</b>\n" + response.getBody().prettyPrint() + "</pre>");

        // STEP 5: Validate response
        System.out.println("\n🔍 VALIDATIONS:");

        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code should be " + expectedStatusCode);
        System.out.println("   ✓ Status code is " + expectedStatusCode);

        long responseTime = response.getTime();
        Assert.assertTrue(responseTime < 3000, "Response time should be < 3 seconds. Actual: " + responseTime + "ms");
        System.out.println("   ✓ Response time: " + responseTime + "ms (< 3000ms)");

        JsonPath jsonPath = response.jsonPath();
        String responseName = jsonPath.getString("name");
        String responseJob = jsonPath.getString("job");
        String updatedAt = jsonPath.getString("updatedAt");

        Assert.assertEquals(responseName, updatedName, "Name should match");
        System.out.println("   ✓ Name updated to: " + responseName);

        Assert.assertEquals(responseJob, updatedJob, "Job should match");
        System.out.println("   ✓ Job updated to: " + responseJob);

        Assert.assertNotNull(updatedAt, "Should have updatedAt timestamp");
        System.out.println("   ✓ Updated at: " + updatedAt);

        ExtentReportManager.logPass("✅ User " + userId + " updated successfully");
        System.out.println("\n✅ TEST PASSED!\n");
    }

    // ==================== TEST 4: POSITIVE - DELETE USER ====================

    @Test(priority = 4, description = "POSITIVE - Delete user successfully")
    public void test04_DeleteUser() {
        System.out.println("\n>>> TEST 4: DELETE USER (POSITIVE)");

        // STEP 1: Define test data
        int userId = 1;
        int expectedStatusCode = 204;  // No Content

        ExtentReportManager.logInfo("<b>Test:</b> Delete User");
        ExtentReportManager.logInfo("<b>API Endpoint:</b> DELETE /users/" + userId);

        System.out.println("\n📤 REQUEST:");
        System.out.println("   Endpoint: DELETE /users/" + userId);
        System.out.println("   (No request body for DELETE)");

        // STEP 2: Send DELETE request
        System.out.println("\n🚀 Sending API request...");
        Response response = userService.deleteUser(userId);

        // STEP 3: Print response
        System.out.println("\n📥 RESPONSE:");
        System.out.println("   Status Code: " + response.getStatusCode());
        System.out.println("   Response Body: (Empty - No Content)");

        ExtentReportManager.logInfo("<b>Response Status:</b> " + response.getStatusCode() + " (No Content)");

        // STEP 4: Validate response
        System.out.println("\n🔍 VALIDATIONS:");

        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code should be " + expectedStatusCode);
        System.out.println("   ✓ Status code is " + expectedStatusCode + " (No Content)");

        long responseTime = response.getTime();
        Assert.assertTrue(responseTime < 3000, "Response time should be < 3 seconds. Actual: " + responseTime + "ms");
        System.out.println("   ✓ Response time: " + responseTime + "ms (< 3000ms)");

        System.out.println("   ✓ User " + userId + " deleted successfully");

        ExtentReportManager.logPass("✅ User " + userId + " deleted successfully");
        System.out.println("\n✅ TEST PASSED!\n");
    }

}

