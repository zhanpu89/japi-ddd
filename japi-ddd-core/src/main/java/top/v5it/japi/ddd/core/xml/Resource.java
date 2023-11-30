/*
 * created on Nov 30, 2009
 */
package top.v5it.japi.ddd.core.xml;

import java.io.IOException;
import java.io.InputStream;


/**
 * The interface for reading resources.
 *
 * @author fangang
 */
public interface Resource {
    /**
     * read resources and return InputStream.
     *
     * @return InputStream
     * @throws IOException
     */
    InputStream getInputStream() throws IOException;

    /**
     * @return get the description of resource for debugging.
     */
    String getDescription();

    /**
     * @param filter the file filter
     */
    void setFilter(Filter filter);

    /**
     * @return the file filter
     */
    Filter getFilter();

    /**
     * @return the full filename include the path.
     */
    String getFileName();
}
