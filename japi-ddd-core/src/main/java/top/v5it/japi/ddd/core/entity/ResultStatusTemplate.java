package top.v5it.japi.ddd.core.entity;

/**
 * 响应状态模板
 *
 * @author zhanpu
 * @date 20-11-23
 */
public interface ResultStatusTemplate {

    /**
     * 返回一个状态码
     *
     * @return 状态码
     */
    int getStatus();

    /**
     * 返回消息说明
     *
     * @return 信息说明
     */
    String getMessage();

}
