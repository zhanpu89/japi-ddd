/*
 * created on Nov 30, 2009
 */
package top.v5it.japi.ddd.core.xml;

import java.io.IOException;

/**
 * read resources by loader.
 *
 * @author 范钢
 */
public interface ResourcePath {

    /**
     * read resources by loader
     *
     * @return the array of Resources
     * @throws IOException
     */
    Resource[] getResources() throws IOException;

    /**
     * @param filter the file filter
     */
    void setFilter(Filter filter);

    /**
     * @return the file filter
     */
    Filter getFilter();
}
