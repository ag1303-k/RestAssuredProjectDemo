package com.apiframework.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UserRequest POJO - For POST and PUT operations
 *
 * ReqRes.in uses different fields for creating/updating users:
 * - "name" instead of "first_name"/"last_name"
 * - "job" instead of "email"
 *
 * Example JSON for POST/PUT:
 * {
 *   "name": "morpheus",
 *   "job": "leader"
 * }
 */
public class UserRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("job")
    private String job;

    // Constructors
    public UserRequest() {
    }

    public UserRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    @Override
    public String toString() {
        return "UserRequest{" +
                "name='" + name + '\'' +
                ", job='" + job + '\'' +
                '}';
    }
}

