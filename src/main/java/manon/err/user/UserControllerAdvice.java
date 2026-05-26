package manon.err.user;

import manon.err.AbstractControllerAdvice;
import manon.err.AbstractManagedException;
import manon.err.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@ControllerAdvice
public class UserControllerAdvice implements AbstractControllerAdvice {

    @ExceptionHandler(PasswordNotMatchException.class)
    @ResponseStatus(BAD_REQUEST)
    @ResponseBody
    public ErrorResponse handleBadRequest(AbstractManagedException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExceptionHandler({ FriendshipExistsException.class, FriendshipRequestExistsException.class, UserExistsException.class })
    @ResponseStatus(CONFLICT)
    @ResponseBody
    public ErrorResponse handleConflict(AbstractManagedException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ExceptionHandler({ FriendshipNotFoundException.class, FriendshipRequestNotFoundException.class, UserNotFoundException.class })
    @ResponseStatus(NOT_FOUND)
    @ResponseBody
    public ErrorResponse handleNotFound(AbstractManagedException error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
