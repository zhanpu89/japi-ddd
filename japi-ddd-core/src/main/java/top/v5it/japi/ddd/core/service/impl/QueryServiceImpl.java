/*
 * Created by 2019年1月24日
 */
package top.v5it.japi.ddd.core.service.impl;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.map.MapUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import top.v5it.japi.ddd.core.dao.QueryDao;
import top.v5it.japi.ddd.core.entity.ResultSet;
import top.v5it.japi.ddd.core.service.QueryService;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * The implement of the generate query service.
 *
 * @author fangang
 */
public class QueryServiceImpl implements QueryService {
    private QueryDao queryDao;

    /**
     * @return the queryDao
     */
    public QueryDao getQueryDao() {
        return queryDao;
    }

    /**
     * @param queryDao the queryDao to set
     */
    public void setQueryDao(QueryDao queryDao) {
        this.queryDao = queryDao;
    }

    @Override
    public ResultSet query(Map<String, Object> params) {
        ResultSet resultSet = new ResultSet();
//        page(params, resultSet);
        aggregate(params, resultSet);

        beforeQuery(params);
        final Map<String, String> orders = MapUtil.get(params, "order", new TypeReference<Map<String, String>>() {
        }, Collections.emptyMap());
        final String order = MapUtil.join(orders, ", ", " ");
        // 通过插件来分页
        final Page<?> page = PageHelper.startPage(MapUtil.getInt(params, "page", 1),
                MapUtil.getInt(params, "size", 10), order);
        // 删除分页参数
        MapUtil.removeAny(params, "page", "size");

        List<?> result = queryDao.query(params);
        resultSet.setCount(page.getTotal());
        resultSet.setPage(page.getPageNum());
        resultSet.setSize(page.getPageSize());
        resultSet.setPages(page.getPages());
        resultSet.setData(result);
        resultSet = afterQuery(params, resultSet);
        return resultSet;
    }

    /**
     * do something before query.
     * It just a hook that override the function in subclass if we need do something before query.
     *
     * @param params the parameters the query need
     */
    protected void beforeQuery(Map<String, Object> params) {
        //just a hook
    }

    /**
     * do something after query.
     * It just a hook that override the function in subclass if we need do something after query.
     *
     * @param params    the parameters the query need
     * @param resultSet the result set before do something.
     * @return the result set after do something.
     */
    protected ResultSet afterQuery(Map<String, Object> params, ResultSet resultSet) {
        //just a hook
        return resultSet;
    }

    /**
     * @param params
     * @param resultSet
     */
    private void page(Map<String, Object> params, ResultSet resultSet) {
        if (params == null || params.isEmpty()) return;
        Object page = params.get("page");
        Object size = params.get("size");
        Object count = params.get("count");

        long cnt = (count == null) ? queryDao.count(params) : new Long(count.toString());
        resultSet.setCount(cnt);

        if (size == null) return;
        int p = (page == null) ? 0 : new Integer(page.toString());
        int s = new Integer(size.toString());
        int firstRow = p * s;
        params.put("page", p);
        params.put("size", s);
        params.put("firstRow", firstRow);
        resultSet.setPage(p);
        resultSet.setSize(s);
    }

    /**
     * @param params
     * @param resultSet
     */
    private void aggregate(Map<String, Object> params, ResultSet resultSet) {
        if (params == null || params.isEmpty()) return;
        @SuppressWarnings("unchecked")
        Map<String, String> aggregation = (Map<String, String>) params.get("aggregation");
        if (aggregation == null || aggregation.isEmpty()) return;

        @SuppressWarnings("unchecked")
        Map<String, Object> aggValue = (Map<String, Object>) params.get("aggValue");
        if (aggValue == null) aggValue = queryDao.aggregate(params);
        resultSet.setAggregation(aggValue);
    }
}
