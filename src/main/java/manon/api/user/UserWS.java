package manon.api.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import manon.document.user.UserEntity;
import manon.dto.user.UserDto;
import manon.dto.user.UserWithSnapshotsDto;
import manon.mapper.user.UserMapper;
import manon.model.user.UserSimpleDetails;
import manon.model.user.form.UserLogin;
import manon.model.user.form.UserPasswordUpdateForm;
import manon.model.user.form.UserUpdateForm;
import manon.service.user.RegistrationService;
import manon.service.user.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import static manon.app.Globals.API.API_USER;
import static manon.util.Tools.Media.JSON;
import static org.springframework.http.HttpStatus.CREATED;

/**
 * User API.
 */
@Tag(name = "Register new user and manipulate own user data. Used by: registered users, except registration that is public.")
@RestController
@RequestMapping(value = API_USER)
@RequiredArgsConstructor
@Slf4j
public class UserWS {

    private final RegistrationService registrationService;

    private final UserService userService;

    /**
     * Register a new user.
     */
    @Operation(summary = "Register and return a new user. This endpoint is public.")
    @PostMapping(consumes = JSON)
    @ResponseStatus(CREATED)
    public UserDto register(@RequestBody @Validated UserLogin userLogin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregister a user.
     */
    @Operation(summary = "Unregister me.")
    @DeleteMapping
    public void delete(@AuthenticationPrincipal UserSimpleDetails user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get user.
     */
    @Operation(summary = "Get my user information.")
    @GetMapping
    public UserDto read(@AuthenticationPrincipal UserSimpleDetails user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get user and linked user snapshots.
     */
    @Operation(summary = "Get my user information and linked user snapshots.")
    @GetMapping("/include/usersnapshots")
    public UserWithSnapshotsDto readAndIncludeUserSnapshots(@AuthenticationPrincipal UserSimpleDetails user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update one user's user field.
     */
    @Operation(summary = "Update my user data.")
    @PutMapping(value = "/field", consumes = JSON)
    public void update(@AuthenticationPrincipal UserSimpleDetails user, @RequestBody @Validated UserUpdateForm userUpdateForm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update current user's password.
     */
    @Operation(summary = "Update my user password.")
    @PutMapping(value = "/password", consumes = JSON)
    public void updatePassword(@AuthenticationPrincipal UserSimpleDetails user, @RequestBody @Validated UserPasswordUpdateForm userPasswordUpdateForm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
