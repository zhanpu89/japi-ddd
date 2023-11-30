/*
 * Created by 2020-06-25 14:15:32
 */
package top.v5it.japi.ddd.core.xml;

import java.io.InputStream;

/**
 * The callback function for reading resources.
 *
 * @author fangang
 */
@FunctionalInterface
public interface ResourceCallBack {
    /**
     * @param inputStream
     */
    void apply(InputStream inputStream);
}
