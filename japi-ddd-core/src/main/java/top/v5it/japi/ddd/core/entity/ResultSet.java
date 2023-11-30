/*
 * Created by 2019年1月25日
 */
package top.v5it.japi.ddd.core.entity;

import java.util.List;
import java.util.Map;

/**
 * The result set of query.
 *
 * @author fangang
 */
public class ResultSet {
    private List<?> data;
    private Integer page;
    private Integer size;
    private Integer pages;
    private Long count;
    private Map<String, Object> aggregation;

    /**
     * @return the data
     */
    public List<?> getData() {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(List<?> data) {
        this.data = data;
    }

    /**
     * @return the page
     */
    public Integer getPage() {
        return page;
    }

    /**
     * @param page the page to set
     */
    public void setPage(Integer page) {
        this.page = page;
    }

    /**
     * @return the size
     */
    public Integer getSize() {
        return size;
    }

    /**
     * @param size the size to set
     */
    public void setSize(Integer size) {
        this.size = size;
    }

    /**
     * @return the count
     */
    public Long getCount() {
        return count;
    }

    /**
     * @param count the count to set
     */
    public void setCount(Long count) {
        this.count = count;
    }

    /**
     * @return the aggregation
     */
    public Map<String, Object> getAggregation() {
        return aggregation;
    }

    /**
     * @param aggregation the aggregation to set
     */
    public void setAggregation(Map<String, Object> aggregation) {
        this.aggregation = aggregation;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }
}
