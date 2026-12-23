package org.crudfeed.server.controller;

import org.crudfeed.logic.service.PostService;
import org.crudfeed.protocol.dto.post.*;
import org.crudfeed.server.security.TokenStore;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;
    private final TokenStore tokenStore;

    public PostController(PostService postService, TokenStore tokenStore) {
        this.postService = postService;
        this.tokenStore = tokenStore;
    }

    @PostMapping("/posts")
    public String createPost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody CreatePostRequestDto dto)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.createPost(userId, dto.content());
    }

    @PatchMapping("/posts")
    public String editPost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody EditPostRequestDto dto)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.editPost(dto.postId(), dto.content(), userId);
    }

    @DeleteMapping("/posts/{id}")
    public String deletePost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.deletePost(id, userId);
    }

    @GetMapping("/feed/{id}")
    public List<ViewPostRequestDto> viewFeedLimit(@PathVariable long id) {
        return postService.viewFeedLimit(id);
    }

    @PostMapping("/posts/replies")
    public String replyToPost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody PostReplyRequestDto dto)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.replyToPost(dto.postId(), userId, dto.content());

    }

    @GetMapping("/posts/me")
    public List<ViewPostRequestDto> showUserPostsById(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.showUserPostsById(userId);
    }

    @GetMapping("/posts/me/likes")
    public List<ViewPostRequestDto> viewUserLikes(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION,  required = false) String authHeader)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.showUserLikes(userId);
    }

    @GetMapping("/posts/{id}")
    public ViewPostRequestDto searchPostById(@PathVariable long id) {
        return postService.searchPostById(id);
    }

    @GetMapping("/posts/search")
    public List<ViewPostRequestDto> searchPostByWords(@RequestParam String words) {
        return postService.searchPostByWords(words);
    }

    @PostMapping("/posts/like/{id}")
    public String likePost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.likePost(id, userId);
    }

    @DeleteMapping("/posts/dislike/{id}")
    public String dislikePost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return postService.dislikePost(id, userId);
    }
}