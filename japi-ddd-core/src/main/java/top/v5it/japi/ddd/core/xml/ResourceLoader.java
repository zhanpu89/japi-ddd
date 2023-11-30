package top.v5it.japi.ddd.core.xml;

import java.io.IOException;

/**
 * The loader for reading resources.
 *
 * @author fangang
 */
public interface ResourceLoader {

    /**
     * @return the filter
     */
    Filter getFilter();

    /**
     * @param filter the filter to set
     */
    void setFilter(Filter filter);

    /**
     * load the resource by the path.
     *
     * @param callback
     * @param path
     * @return whether loaded the resource success.
     * @throws IOException
     */
    boolean loadResource(ResourceCallBack callback, String path) throws IOException;

    /**
     * load the resource by one more paths.
     *
     * @param callback
     * @param paths
     * @return whether loaded the resource success.
     * @throws IOException
     */
    boolean loadResource(ResourceCallBack callback, String... paths) throws IOException;
}