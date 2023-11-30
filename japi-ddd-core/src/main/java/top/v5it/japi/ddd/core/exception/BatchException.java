package top.v5it.japi.ddd.core.exception;

/**
 * @author zhanpu
 * @date 2023/3/28
 */
public class BatchException extends RuntimeException {
    private static final long serialVersionUID = 1692034600047583826L;

    public BatchException() {
        super();
    }

    public BatchException(String message) {
        super(message);
    }

    public BatchException(String message, Throwable cause) {
        super(message, cause);
    }

    public BatchException(Throwable cause) {
        super(cause);
    }

    protected BatchException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
