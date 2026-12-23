package org.crudfeed.server.controller;

import org.crudfeed.protocol.dto.account.*;
import org.crudfeed.logic.service.AuthService;
import org.crudfeed.logic.service.UserService;
import org.crudfeed.server.security.TokenStore;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final AuthService authService;
    private final UserService userService;
    private final TokenStore tokenStore;

    public UserController(AuthService authService, UserService userService, TokenStore tokenStore) {
        this.authService = authService;
        this.userService = userService;
        this.tokenStore = tokenStore;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<AuthResultResponseDto> signUp(@RequestBody SignUpRequestDto dto) {
        AuthResultResponseDto result = authService.signUp(
                dto.email(), dto.nickname(), dto.displayName(), dto.password()
        );
        if (!result.ok() || result.user() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
        return tokenResponse(result);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResultResponseDto> signIn(@RequestBody SignInRequestDto dto) {
        AuthResultResponseDto result = authService.signIn(dto.email(), dto.password());
        if (!result.ok() || result.user() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
        }
        return tokenResponse(result);
    }

    private ResponseEntity<AuthResultResponseDto> tokenResponse(AuthResultResponseDto result) {
        String token = tokenStore.createToken(result.user().id());
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(result);
    }

    @GetMapping("/users/{id}/banned")
    public GetBannedDto getBanned(@PathVariable long id) {
        return userService.getBanned(id);
    }

    @GetMapping("/status")
    public String status() {
        return "ONLINE";
    }

    @PostMapping("/subscriptions/{nickname}")
    public String subscribe(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable String nickname)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.subscribe(userId, nickname);
    }

    @DeleteMapping("/subscriptions/{nickname}")
    public String unsubscribe(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable String nickname)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.unsubscribe(userId, nickname);
    }

    @PostMapping("/friends/{nickname}")
    public String addFriend(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable String nickname)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.addOrRemoveFriend(userId, nickname, "add");
    }

    @DeleteMapping("/friends/{nickname}")
    public String removeFriend(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable String nickname)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.addOrRemoveFriend(userId, nickname, "remove");
    }

    @GetMapping("/friends")
    public List<ShowFriendsListDto> showFriendsList(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.showFriendsList(userId);
    }

    @GetMapping("/users/{nickname}")
    public ViewAccountPageDto viewAccountPage(@PathVariable String nickname) {
            return userService.viewAccountPage(nickname);
    }

    @PatchMapping("/users/me/bio")
    public String editAccountPage(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody String content) {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.editAccountPage(userId, content);
    }

    @PatchMapping("/users/me/email")
    public String changeEmail(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody String email) {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.changeEmail(email, userId);
    }

    @PatchMapping("/users/me/nickname")
    public String changeNickname(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody String nickname) {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.changeName(nickname, userId);
    }

    @PatchMapping("/users/me/display-name")
    public String changeDisplayName(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody String displayName) {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.changeDisplayName(displayName, userId);
    }

    @PatchMapping("/users/me/password")
    public String changePassword(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody String password) {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.changePass(password, userId);
    }

    @DeleteMapping("/users/me")
    public String deleteAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @RequestBody DeleteAccountRequestDto dto)
    {
        long userId = tokenStore.requireUserId(authHeader);
        return userService.deleteAccount("y", userId, dto.email(), dto.nickname());
    }

    @GetMapping("/users/by-id/{id}")
    public String getNicknameById(@PathVariable long id) {
        return userService.getNicknameById(id);
    }
}