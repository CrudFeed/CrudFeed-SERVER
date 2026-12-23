package org.crudfeed.server.controller;

import org.crudfeed.protocol.dto.mod.ModActionRoleResultResponseDto;
import org.crudfeed.protocol.dto.mod.ModShowResponseDto;
import org.crudfeed.logic.service.ModService;
import org.crudfeed.server.security.TokenStore;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ModController {

    private final ModService modService;
    private final TokenStore tokenStore;

    public ModController(ModService modService, TokenStore tokenStore) {
        this.modService = modService;
        this.tokenStore = tokenStore;
    }

    @PatchMapping("/mod/users/ban/{id}")
    public String modBanAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modBanOrUnbanAccount(modId, id, "ban");
    }
    @PatchMapping("/mod/users/unban/{id}")
    public String modUnbanAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modBanOrUnbanAccount(modId, id, "unban");
    }

    @DeleteMapping("/mod/users/{id}")
    public String modDeleteAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modDeleteOrRestoreAccount(modId, id, "delete");
    }

    @PatchMapping("/mod/users/restore/{id}")
    public String modRestoreAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modDeleteOrRestoreAccount(modId, id,  "restore");
    }

    @PatchMapping("/mod/users/promote/{id}")
    public ModActionRoleResultResponseDto modPromoteAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modPromoteOrDemoteAccount(modId, id,  "promote");
    }

    @PatchMapping("/mod/users/demote/{id}")
    public ModActionRoleResultResponseDto modDemoteAccount(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modPromoteOrDemoteAccount(modId, id,  "demote");
    }

    @DeleteMapping("/mod/posts/delete/{id}")
    public String modDeletePost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modDeleteOrRestorePost(modId, id, "delete");
    }

    @PatchMapping("/mod/posts/restore/{id}")
    public String modRestorePost(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modDeleteOrRestorePost(modId, id,  "restore");
    }

    @GetMapping("/mod/users/{id}")
    public ModShowResponseDto modShow(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authHeader,
            @PathVariable long id)
    {
        long modId = tokenStore.requireUserId(authHeader);
        return modService.modShow(modId, id);
    }
}