package com.apiframework.services;

import com.apiframework.pojo.Post;
import com.apiframework.utils.ConfigReader;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;

/**
 * PostService - Contains all Post API related methods
 * Service class for Post related API operations
 */
public class PostService extends BaseService {
    private static final Logger logger = LogManager.getLogger(PostService.class);
    private final String POSTS_ENDPOINT = ConfigReader.getEndpoint("posts");

    /**
     * Get all posts
     */
    public Response getAllPosts() {
        logger.info("Fetching all posts");
        return getRequest(POSTS_ENDPOINT);
    }

    /**
     * Get post by ID
     */
    public Response getPostById(int postId) {
        logger.info("Fetching post with ID: " + postId);
        return getRequest(POSTS_ENDPOINT, String.valueOf(postId));
    }

    /**
     * Create new post
     */
    public Response createPost(Post post) {
        logger.info("Creating new post with title: " + post.getTitle());
        return postRequest(POSTS_ENDPOINT, post);
    }

    /**
     * Update post
     */
    public Response updatePost(int postId, Post post) {
        logger.info("Updating post with ID: " + postId);
        return putRequest(POSTS_ENDPOINT, String.valueOf(postId), post);
    }

    /**
     * Delete post
     */
    public Response deletePost(int postId) {
        logger.info("Deleting post with ID: " + postId);
        return deleteRequest(POSTS_ENDPOINT, String.valueOf(postId));
    }

    /**
     * Parse response to Post object
     */
    public Post parsePostResponse(Response response) {
        return response.as(Post.class);
    }

    /**
     * Parse response to Post list
     */
    public List<Post> parsePostsResponse(Response response) {
        Post[] postsArray = response.as(Post[].class);
        return Arrays.asList(postsArray);
    }
}

