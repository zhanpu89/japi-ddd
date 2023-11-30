package top.v5it.japi.ddd.core.service;

import java.io.File;
import java.util.Map;

/**
 * 上传服务
 *
 * @author zhanpu
 * @date 2023/4/14
 */
public interface FileService {

    /**
     * 上传文件处理
     *
     * @param file
     * @param params
     * @return
     */
    Object processor(File file, Map<String, Object> params);

}
