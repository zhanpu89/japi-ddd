/*
 * create by 2020年1月30日 上午11:28:38
 */
package top.v5it.japi.ddd.core.cache;

import top.v5it.japi.ddd.core.entity.Entity;

import java.io.Serializable;
import java.util.Collection;

/**
 * The basic cache used by ddd repository.
 *
 * @author fangang
 * @see top.v5it.japi.ddd.core.repository
 */
public interface BasicCache {
    /**
     * @param vo the value object
     */
    <S extends Serializable, T extends Entity<S>> void set(T vo);

    /**
     * @param id
     * @param template
     * @return the value object
     */
    <S extends Serializable, T extends Entity<S>> T get(S id, T template);

    /**
     * @param id
     * @param template
     */
    <S extends Serializable, T extends Entity<S>> void delete(S id, T template);

    /**
     * @param vos the list of value objects.
     */
    <S extends Serializable, T extends Entity<S>> void setForList(Collection<T> vos);

    /**
     * @param ids      the list of id
     * @param template
     * @return the list of value objects
     */
    <S extends Serializable, T extends Entity<S>> Collection<T> getForList(Collection<S> ids, T template);

    /**
     * @param ids      the list of id
     * @param template
     */
    <S extends Serializable, T extends Entity<S>> void deleteForList(Collection<S> ids, T template);
}
