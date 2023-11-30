package top.v5it.japi.ddd.core.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * 系统所有状态定义
 *
 * @author zhanpu
 */
@Getter
@RequiredArgsConstructor
public enum ResultStatus implements ResultStatusTemplate {

    /**
     * 成功
     */
    SUCCESS(200, "成功"),

    /**
     * 客户端请求参数非法，用于请求参数逻辑检验不通过情况
     */
    PARAM_ERROR(400, "协议或者参数非法"),

    /**
     * 客户端请求签名验证失败，客户端需按服务端要求签名
     */
    SIGN_ERROR(401, "请求签名验证失败"),

    /**
     * 客户端所请求资源权限不足，要求客户端先授权
     */
    NO_AUTH(403, "请求权限不足"),

    /**
     * 客户端请求资源不存在，请求参数错误或服务端资源尚未准备好
     */
    NOT_FOUND(404, "请求资源不存在"),

    /**
     * 客户端请求需要授权token
     */
    TOKEN_AUTH(433, "TOKEN无效"),

    /**
     * 客户端请求不予支持，适用于在请求业务时不符合规则所对应的响应码
     */
    UNSUPPORTED(415, "请求不予支持"),

    /**
     * 请求超过规定频率限制，服务端对应接口有频率限制，客户频繁请求超过了规定限制
     */
    RATE_LIMIT_EXCEEDED(429, "请求超过规定频率限制"),

    /**
     * 服务端系统错误，一般服务端编码错误或服务端异常情况
     */
    SYSTEM_ERROR(500, "系统错误"),

    /**
     * 服务端请求第三方服务不可用，请求第三方服务下线或第三方服务异常情况
     */
    THIRD_SERVICE_UNAVAILABLE(502, "第三方服务不可用"),

    /**
     * 服务端不可用，
     */
    SERVICE_UNAVAILABLE(503, "服务不可用"),

    /**
     * 未知错误
     */
    UNKNOWN_ERROR(510, "未知错误");

    private final int status;
    private final String message;

    /**
     * 按name查找{@link ResultStatus}并返回，未找到默认返回{@link ResultStatus#SYSTEM_ERROR}
     *
     * @param name 枚举名称
     * @return {@link ResultStatus}
     */
    public static ResultStatus nullValueOf(final String name) {
        return Optional
                .of(valueOf(name))
                .orElse(SYSTEM_ERROR);
    }

    /**
     * 按name查找{@link ResultStatus}并返回，否则按status查找，
     * 未找到默认返回{@link ResultStatus#SYSTEM_ERROR}
     *
     * @param name   枚举名称
     * @param status 状态码
     * @return {@link ResultStatus}
     */
    public static ResultStatus nullValueOf(final String name, final int status) {
        return Optional
                .of(valueOf(name))
                .orElseGet(() ->
                        Stream
                                .of(values())
                                .filter(v -> v.status == status)
                                .findFirst()
                                .orElse(SYSTEM_ERROR)
                );
    }

}
