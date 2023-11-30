package top.v5it.japi.ddd.core.exception;

/**
 * @author zhanpu
 * @date 2023/3/29
 */
public class NotFoundException extends RuntimeException {
    private static final long serialVersionUID = -2514787188503456336L;

    public NotFoundException() {
        super();
    }

    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public NotFoundException(Throwable cause) {
        super(cause);
    }

    protected NotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
