/*
 * create by 2020年1月30日 下午12:12:14
 */
package top.v5it.japi.ddd.core.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import top.v5it.japi.ddd.core.entity.Entity;
import top.v5it.japi.ddd.core.exception.DaoException;

import java.io.Serializable;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * The cache implement for redis.
 *
 * @author fangang
 */
@Slf4j
@RequiredArgsConstructor
public class RedisCache implements BasicCache {
    private static final String SPLITTER = "#";
    private static final long TIMEOUT = 20;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public <S extends Serializable, T extends Entity<S>> void set(T entity) {
        if (entity == null) return;
        String key = generateKey(entity, entity.getId());
        log.debug("set a value object to cache: {key: " + key + ", value: " + entity + "}");
        redisTemplate.opsForValue().set(key, entity, TIMEOUT, TimeUnit.SECONDS);
    }

    @Override
    public <S extends Serializable, T extends Entity<S>> T get(S id, T template) {
        if (id == null || template == null) return null;
        String key = generateKey(template, id);
        Object entity = redisTemplate.opsForValue().get(key);
        if (entity == null) return null;
        log.debug("get a value object from cache: {key: " + key + ", value: " + entity + "}");
        return object2Entity(entity, template);
    }

    @Override
    public <S extends Serializable, T extends Entity<S>> void delete(S id, T template) {
        if (id == null || template == null) return;
        String key = generateKey(template, id);
        log.debug("delete a value object from cache: {key: " + key + "}");
        redisTemplate.delete(key);
    }

    @Override
    public <S extends Serializable, T extends Entity<S>> void setForList(Collection<T> entities) {
        if (entities == null || entities.isEmpty()) return;
        Map<String, Entity<S>> map = new HashMap<>();
        for (Entity<S> entity : entities) {
            String key = generateKey(entity, entity.getId());
            map.put(key, entity);
        }
        log.debug("set a list of value objects to cache: {values: " + entities + "}");
        redisTemplate.opsForValue().multiSet(map);
    }

    @Override
    public <S extends Serializable, T extends Entity<S>> List<T> getForList(Collection<S> ids, T template) {
        if (ids == null || template == null) return null;
        List<String> keys = new ArrayList<>();
        for (S id : ids) {
            String key = generateKey(template, id);
            keys.add(key);
        }
        List<Object> values = redisTemplate.opsForValue().multiGet(keys);
        if (values == null) return null;
        List<T> entities = new ArrayList<>();
        for (Object value : values) {
            T entity = object2Entity(value, template);
            entities.add(entity);
        }
        log.debug("get a list of value objects from cache: {keys: " + keys + ", values: " + entities + "}");
        return entities;
    }

    @Override
    public <S extends Serializable, T extends Entity<S>> void deleteForList(Collection<S> ids, T template) {
        if (ids == null || template == null) return;
        List<String> keys = new ArrayList<>();
        for (S id : ids) {
            String key = generateKey(template, id);
            keys.add(key);
        }
        log.debug("delete a list of value objects from cache: {keys: " + keys + "}");
        redisTemplate.delete(keys);
    }

    /**
     * @param obj
     * @param template
     * @return convert an object to entity
     */
    @SuppressWarnings("unchecked")
    private <S extends Serializable, T extends Entity<S>> T object2Entity(Object obj, T template) {
        if (obj == null || template == null) return null;
        if (!template.getClass().equals(obj.getClass()))
            throw new DaoException("the object must be an entity[" + obj.getClass() + "]");
        return (T) obj;
    }

    /**
     * @param entity the value object
     * @param id
     * @return generate the key with a certain rule.
     */
    private <S extends Serializable, T extends Entity<S>> String generateKey(T entity, S id) {
        String clazz = entity.getClass().getName();
        return clazz + SPLITTER + id;
    }
}
