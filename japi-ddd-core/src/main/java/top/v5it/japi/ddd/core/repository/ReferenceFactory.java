/*
 * create by 2020年2月4日 下午5:54:31
 */
package top.v5it.japi.ddd.core.repository;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import top.v5it.japi.ddd.core.dao.impl.factory.Ref;
import top.v5it.japi.ddd.core.entity.Entity;
import top.v5it.japi.ddd.core.exception.OrmException;
import top.v5it.japi.ddd.core.util.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

/**
 * @author fangang
 */
public class ReferenceFactory<S extends Serializable> {
    private Ref ref;
    private Entity<S> entity;
    private ApplicationContext context;

    public ReferenceFactory(ApplicationContext context) {
        this.context = context;
    }

    /**
     * @param ref
     * @param entity
     */
    public void build(Ref ref, Entity<S> entity) {
        this.ref = ref;
        this.entity = entity;

        String refType = ref.getRefType();
        if ("oneToOne".equals(refType)) {
            Object value = loadOfOneToOne(ref);
            setValueOfRefToEntity(value);
        }
        if ("manyToOne".equals(refType)) {
            Object value = loadOfManyToOne(ref);
            setValueOfRefToEntity(value);
        }
        if ("oneToMany".equals(refType)) {
            List<Object> list = loadOfOneToMany(ref);
            setListOfRefToEntity(list);
        }
        if ("manyToMany".equals(refType)) {
            throw new OrmException("Don't support the many to many relation now!");
        }
    }

    /**
     * @param ref
     * @return
     */
    private Object loadOfOneToOne(Ref ref) {
        S id = entity.getId();
        String bean = ref.getBean();
        Object service = getBean(bean);
        String methodName = ref.getMethod();
        Method method = getMethod(service, methodName);
        try {
            return method.invoke(service, id);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new OrmException("error when invoking the service by reflect", e);
        }
    }

    /**
     * @param ref
     * @return
     */
    private Object loadOfManyToOne(Ref ref) {
        String refKey = ref.getRefKey();
        Object id = BeanUtils.getValueByField(entity, refKey);
        if (Objects.isNull(id)) return null;
        String bean = ref.getBean();
        Object service = getBean(bean);
        String methodName = ref.getMethod();
        Method method = getMethod(service, methodName);
        try {
            return method.invoke(service, id);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new OrmException("error when invoking the service by reflect", e);
        }
    }

    /**
     * @param ref
     * @param vo
     * @return
     */
    @SuppressWarnings("unchecked")
    private List<Object> loadOfOneToMany(Ref ref) {
        S id = entity.getId();
        String bean = ref.getBean();
        Object service = getBean(bean);
        String methodName = ref.getMethod();
        Method method = getMethod(service, methodName);
        try {
            return (List<Object>) method.invoke(method, id);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new OrmException("error when invoking the service by reflect", e);
        }
    }

    /**
     * get bean in the spring context by name.
     *
     * @param name the bean name
     * @return the instance of the bean
     */
    private Object getBean(String name) {
        if (Objects.isNull(name) || name.isEmpty()) throw new OrmException("The bean name is empty!");
        try {
            return context.getBean(name);
        } catch (NoSuchBeanDefinitionException e) {
            throw new OrmException("No such bean definition in the spring context!", e);
        } catch (BeansException e) {
            throw new OrmException("error when get the bean[" + name + "]");
        }
    }

    /**
     * get the method of the service by name, using reflect.
     *
     * @param service
     * @param name    the name of the method
     * @return the reference of the method
     */
    private Method getMethod(Object service, String name) {
        if (Objects.isNull(name) || name.isEmpty()) throw new OrmException("The method name is empty!");
        Method[] allOfMethods = service.getClass().getDeclaredMethods();
        for (Method method : allOfMethods) {
            if (method.getName().equals(name)) return method;
        }
        throw new OrmException("No such method[" + name + "] in the service[" + service.getClass().getName() + "]");
    }

    /**
     * set value of the join to the entity.
     *
     * @param list the list of value.
     */
    private void setValueOfRefToEntity(Object value) {
        String name = ref.getName();
        BeanUtils.setValueByField(entity, name, value);
    }

    /**
     * set value of the join to the entity.
     *
     * @param list the list of value.
     */
    private void setListOfRefToEntity(List<Object> list) {
        String name = ref.getName();
        BeanUtils.setValueByField(entity, name, list);
    }
}
