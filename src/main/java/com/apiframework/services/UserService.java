package com.apiframework.services;

import com.apiframework.pojo.User;
import com.apiframework.pojo.UserRequest;
import com.apiframework.utils.ConfigReader;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * UserService - Contains all User API related methods for ReqRes.in API
 * This is where we define reusable methods for User API operations
 * Service classes contain the actual API calls
 *
 * ReqRes.in is a simple REST API for testing and prototyping
 * Base URL: https://reqres.in/api
 */
public class UserService extends BaseService {
    private static final Logger logger = LogManager.getLogger(UserService.class);
    private final String USERS_ENDPOINT = ConfigReader.getEndpoint("users");

    /**
     * Get all users with optional query parameters
     * Example: getAllUsers("?page=2") to get page 2
     */
    public Response getAllUsers(String queryParams) {
        logger.info("Fetching all users with params: " + queryParams);
        return getRequest(USERS_ENDPOINT + queryParams);
    }

    /**
     * Get all users from page 1 (default)
     */
    public Response getAllUsers() {
        logger.info("Fetching all users (default page)");
        return getRequest(USERS_ENDPOINT);
    }

    /**
     * Get user by ID
     * Example: getUserById(2) - gets user with ID 2
     */
    public Response getUserById(int userId) {
        logger.info("Fetching user with ID: " + userId);
        return getRequest(USERS_ENDPOINT, String.valueOf(userId));
    }

     /* Create new user (using User POJO)
     * Create new user
     * Note: ReqRes.in simulates creation but doesn't actually store data
     */
    public Response createUser(User user) {
        logger.info("Creating new user: " + user.getFirstName() + " " + user.getLastName());
        return postRequest(USERS_ENDPOINT, user);
    }

     /* Create new user (using UserRequest POJO - correct format for ReqRes.in)
     * ReqRes.in POST expects: {"name": "...", "job": "..."}
     */
    public Response createUser(UserRequest userRequest) {
        logger.info("Creating new user: " + userRequest.getName() + " (Job: " + userRequest.getJob() + ")");
        return postRequest(USERS_ENDPOINT, userRequest);
    }

    /**
     * Create new user (using Map - SIMPLE approach for beginners)
     * ReqRes.in POST expects: {"name": "...", "job": "..."}
     * This is the simplest way - no POJO classes needed!
     */
    public Response createUserWithMap(Map<String, String> userData) {
        logger.info("Creating new user with Map data: " + userData.get("name"));
        return postRequest(USERS_ENDPOINT, userData);
    }

    /**
     * Update user (using User POJO)
     * Update user
     * Note: ReqRes.in simulates update but doesn't actually modify data
     */
    public Response updateUser(int userId, User user) {
        logger.info("Updating user with ID: " + userId);
        return putRequest(USERS_ENDPOINT, String.valueOf(userId), user);
    }
    /**
     * Update user (using UserRequest POJO - correct format for ReqRes.in)
     * ReqRes.in PUT expects: {"name": "...", "job": "..."}
     */
    public Response updateUser(int userId, UserRequest userRequest) {
        logger.info("Updating user with ID: " + userId);
        return putRequest(USERS_ENDPOINT, String.valueOf(userId), userRequest);
    }

    /**
     * Update user (using Map - SIMPLE approach for beginners)
     * This is the simplest way - no POJO classes needed!
     */
    public Response updateUserWithMap(int userId, Map<String, String> userData) {
        logger.info("Updating user " + userId + " with Map data: " + userData.get("name"));
        return putRequest(USERS_ENDPOINT, String.valueOf(userId), userData);
    }

    /**
     * Delete user
     * Note: ReqRes.in simulates deletion (returns 204 No Content)
     */
    public Response deleteUser(int userId) {
        logger.info("Deleting user with ID: " + userId);
        return deleteRequest(USERS_ENDPOINT, String.valueOf(userId));
    }

    /**
     * Parse response to User object (from data field)
     */
    public User parseUserResponse(Response response) {
        return response.jsonPath().getObject("data", User.class);
    }

    /**
     * Parse response to User list (from data array)
     */
    public List<User> parseUsersResponse(Response response) {
        return response.jsonPath().getList("data", User.class);
    }
}



