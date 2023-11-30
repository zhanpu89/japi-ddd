package top.v5it.japi.ddd.core.dao.impl;

import lombok.AccessLevel;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 包装sql语句
 *
 * @author zhanpu
 * @date 2023/4/3
 */
@Getter(AccessLevel.PROTECTED)
public abstract class Wrapper<T> {

    private final T entity;
    private final List<Condition> conditions;
    private final Map<String, Object> segments;
    private final List<String> columnSegments;

    protected Wrapper(T entity) {
        this.entity = entity;
        this.conditions = new ArrayList<>();
        this.segments = new HashMap<>();
        this.columnSegments = new ArrayList<>();
    }

    protected void addSegment(String key, Object value) {
        this.segments.put(key, value);
    }

    protected void addCondition(Condition condition) {
        this.conditions.add(condition);
    }

    protected void addColumnSegments(String segment) {
        this.columnSegments.add(segment);
    }

    protected String getSql() {
        return "";
    }

}
