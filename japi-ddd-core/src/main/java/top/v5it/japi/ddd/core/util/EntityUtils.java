/*
 * Created by 2021-01-04 11:13:31
 */
package top.v5it.japi.ddd.core.util;

import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONUtil;
import top.v5it.japi.ddd.core.entity.Entity;
import top.v5it.japi.ddd.core.exception.OrmException;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.*;

/**
 * @author fangang
 */
public class EntityUtils {
    /**
     * create an entity by class name.
     *
     * @param className
     * @return the entity
     */
    public static <S extends Serializable> Entity<S> createEntity(String className) {
        try {
            @SuppressWarnings("unchecked")
            Class<? extends Entity<S>> clazz = (Class<? extends Entity<S>>) Class.forName(className).asSubclass(Entity.class);
            return createEntity(clazz);
        } catch (ClassNotFoundException e) {
            throw new OrmException("error because the entity [" + className + "] must exits and extends the class [Entity]", e);
        }
    }

    /**
     * create an entity by class name.
     *
     * @param className
     * @return the entity
     */
    public static <S extends Serializable> Entity<S> createEntity(String className, S id) {
        Entity<S> entity = createEntity(className);
        entity.setId(id);
        return entity;
    }

    /**
     * create an entity by class
     *
     * @param clazz
     * @return the entity
     */
    public static <T extends Entity<S>, S extends Serializable> T createEntity(Class<T> clazz) {
        try {
            return clazz.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new OrmException("error when instance the entity [" + clazz.getName() + "]", e);
        }
    }

    /**
     * @param entity
     * @return
     */
    public static <T extends Entity<S>, S extends Serializable> T cloneEntity(T entity) {
        @SuppressWarnings("unchecked")
        T clone = (T) entity.clone();
        Field[] fields = entity.getClass().getDeclaredFields();
        for (Field field : fields) {
            Object value = BeanUtils.getValueByField(entity, field.getName());
            BeanUtils.setValueByField(clone, field.getName(), value);
        }
        return clone;
    }

    /**
     * @param clazz
     * @return whether the clazz is an entity
     */
    public static boolean isEntity(Class<?> clazz) {
        if (Entity.class.isAssignableFrom(clazz)) return true;
        return false;
    }

    /**
     * create an entity and set values in it.
     *
     * @param clazz the class of the entity
     * @param json  the map of values
     * @return the entity with values
     */
    public static <T extends Entity<S>, S extends Serializable> T createEntity(Class<T> clazz, Map<String, Object> json) {
        if (Objects.isNull(clazz)) throw new OrmException("please give the class of the entity");
        T entity = createEntity(clazz);
        if (Objects.nonNull(json) && !json.isEmpty())
            for (String fieldName : json.keySet())
                setValueToEntity(entity, fieldName, json.get(fieldName));
        return entity;
    }

    /**
     * set the value to the field of the entity
     *
     * @param entity
     * @param fieldName
     */
    public static <S extends Serializable> void setValueToEntity(Entity<S> entity, String fieldName, Object value) {
        String firstStr = fieldName.substring(0, 1);
        String setMethodName = "set" + firstStr.toUpperCase() + fieldName.substring(1);
        Method method = BeanUtils.getMethodIfExists(entity, setMethodName);
        if (Objects.isNull(method)) return;
        Type[] allOfParameterTypes = method.getGenericParameterTypes();
        Type firstOfParameterType = allOfParameterTypes[0];
        Object obj = BeanUtils.bind(firstOfParameterType, value);
        try {
            method.invoke(entity, obj);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            //throw new OrmException("error when invoke the method of an entity: "+setMethodName, e);
        }
    }

    /**
     * get the value of the field of the entity
     *
     * @param entity
     * @param fieldName
     * @return the value
     */
    public static <S extends Serializable> Object getValueFromEntity(Entity<S> entity, String fieldName) {
        String firstStr = fieldName.substring(0, 1);
        String getMethodName = "get" + firstStr.toUpperCase() + fieldName.substring(1);
        Method method = BeanUtils.getMethod(entity, getMethodName);
        try {
            return method.invoke(entity);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new OrmException("error when invoke the method of an entity: " + getMethodName, e);
        }
    }

    /**
     * downcast to the entity by the type, decode the json and write to the entity.
     *
     * @param type the type of the entity
     * @param json the json string
     * @return the entity object
     */
    public static <T extends Entity<S>, S extends Serializable> T bindEntity(Class<T> type, String json) {
        json = json.replace("=", ":");
        @SuppressWarnings("unchecked")
        Map<String, Object> jsonMap = JSONUtil.toBean(json, Map.class);
        return EntityUtils.createEntity(type, jsonMap);
    }

    /**
     * downcast to the collection of the entities by the type,
     * decode the json and write to the entity.
     *
     * @param type the type of the entity
     * @param json the json array string
     * @return the collection of the entities
     */
    public static <T extends Entity<S>, S extends Serializable>
    Collection<T> bindListOrSetOfEntity(Class<T> type, Object value) {
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> listOfMap = (List<Map<String, Object>>) value;
        List<T> list = new ArrayList<>();
        for (Map<String, Object> map : listOfMap) list.add(createEntity(type, map));
        return list;
    }
}