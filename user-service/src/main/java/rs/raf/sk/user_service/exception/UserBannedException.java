package rs.raf.sk.user_service.exception;

import org.springframework.http.HttpStatus;

public class UserBannedException extends CustomException {
    public UserBannedException(String message) {
        super(message, ErrorCode.USER_BANNED, HttpStatus.NOT_FOUND);
    }
}
