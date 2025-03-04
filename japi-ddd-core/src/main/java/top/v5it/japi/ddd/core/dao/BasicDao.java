/*
 * Created by 2019年4月17日
 */
package top.v5it.japi.ddd.core.dao;

import org.apache.ibatis.cursor.Cursor;
import top.v5it.japi.ddd.core.dao.impl.Wrapper;
import top.v5it.japi.ddd.core.entity.Entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * The basic dao for generic insert, update, delete operations.
 *
 * @author fangang
 */
public interface BasicDao {
    /**
     * insert an entity into table.
     *
     * @param entity
     */
    <T> void insert(T entity);

    /**
     * update an entity.
     *
     * @param entity
     */
    <T> void update(T entity);

    /**
     * if not exists, then insert, else update.
     *
     * @param entity
     */
    <T> void insertOrUpdate(T entity);

    /**
     * insert a list of value objects, and if exists, then update.
     *
     * @param list
     */
    <T, S extends Collection<T>> void insertOrUpdateForList(S list);

    /**
     * delete an entity.
     * note: you must load the entity first or do like this:
     * <pre>
     * User user = new User();
     * user.setId("C0001");
     * dao.delete(user);
     * </pre>
     *
     * @param entity
     */
    <T> void delete(T entity);

    /**
     * delete a list of value objects.
     *
     * @param list
     */
    <T, S extends Collection<T>> void deleteForList(S list);

    /**
     * @param ids
     * @param template
     */
    <S extends Serializable, T extends Entity<S>> void deleteForList(Collection<S> ids, T template);

    /**
     * load an entity by id.
     *
     * @param id
     * @param template just an empty object to know which class
     * @return entity
     */
    <S extends Serializable, T extends Entity<S>> T load(S id, T template);

    /**
     * load a list of entity by their ids.
     *
     * @param ids      the list of id
     * @param template just an empty object to know which class
     * @return list of entity
     */
    <S extends Serializable, T extends Entity<S>> List<T> loadForList(Collection<S> ids, T template);

    /**
     * load all entities according to a condition, which the condition come from the template.
     * for example: I want to load all of the items of an order, then the template is the orderItem
     * and set the orderId of the template. Then it will load all the items of this order.
     *
     * @param template just an empty object to know which class, and set the condition to it.
     * @return list of entities.
     */
    <S extends Serializable, T extends Entity<S>> List<T> loadAll(T template);

    /**
     * delete an entity by id.
     *
     * @param id
     * @param template just an empty object to know which class
     */
    <S extends Serializable, T extends Entity<S>> void delete(S id, T template);

    /**
     * 流式查询，按test过虑数据
     *
     * @param template
     * @param test
     * @param <S>
     * @param <T>
     * @return
     */
    <S extends Serializable, T extends Entity<S>> List<T> cursorAll(T template, Predicate<T> test);

    /**
     * 流式查询
     *
     * @param template
     * @param <S>
     * @param <T>
     * @return
     */
    <S extends Serializable, T extends Entity<S>> Cursor<Map<String, Object>> cursorAll(T template);

    /**
     * 按条件加载所有
     *
     * @param wrapper
     * @param <S>
     * @param <T>
     * @return
     */
    <S extends Serializable, T extends Entity<S>> List<T> loadAllByCondition(Wrapper<T> wrapper);

    /**
     * 按组合加载
     *
     * @param wrapper
     * @param <S>
     * @param <T>
     * @return
     */
    <S extends Serializable, T extends Entity<S>> List<Map<String, Object>> loadAllByCombination(Wrapper<T> wrapper);

    /**
     * 执行sql
     *
     * @param wrapper
     * @param <T>
     * @return
     */
    <T> List<T> execute(Wrapper<T> wrapper);

    /**
     * 查询并返回单条记录
     *
     * @param wrapper
     * @param <T>
     * @return
     */
    <T> Optional<T> one(Wrapper<T> wrapper);

    /**
     * 流式查询
     *
     * @param wrapper
     * @param <S>
     * @param <T>
     * @return
     */
    <S extends Serializable, T extends Entity<S>> Cursor<Map<String, Object>> cursorAll(Wrapper<T> wrapper);

    /**
     * 通过jdbc方式批量插入
     *
     * @param list
     * @param <T>
     * @param <S>
     */
    <T, S extends Collection<T>> void jdbcInsertForList(S list);

}
