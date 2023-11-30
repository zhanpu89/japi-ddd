/*
 * Created by 2019年4月17日
 */
package top.v5it.japi.ddd.core.dao.impl.factory;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import top.v5it.japi.ddd.core.exception.DaoException;
import top.v5it.japi.ddd.core.xml.XmlBuildFactoryTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The factory that get the configure of the value objects.
 *
 * @author fangang
 */
public class VObjFactory extends XmlBuildFactoryTemplate {
    private static final Map<String, VObj> vObjMap = new HashMap<>();
    private final String vObjFile = "classpath:vObj.xml";

    /**
     * The default constructor.
     */
    public VObjFactory(String vObjFilepath) {
        if (!vObjMap.isEmpty()) return;
        vObjFilepath = Objects.toString(vObjFilepath, vObjFile);
        initFactory(vObjFilepath.split(","));
    }

    /**
     * get the configure of the certain value object.
     *
     * @param clazz the class name of the value object
     * @return the configure of the value object
     */
    public static VObj getVObj(String clazz) {
        VObj vObj = vObjMap.get(clazz);
        if (vObj == null) throw new DaoException("Not found the value object[" + clazz + "] in the vObj.xml!");
        return vObj;
    }

    /**
     * decode a value object configure and load into the factory.
     *
     * @param element
     */
    @Override
    protected void loadBean(Element element) {
        VObj vObj = new VObj();
        String clazz = element.getAttribute("class");
        vObj.setClazz(clazz);
        String tableName = element.getAttribute("tableName");
        vObj.setTable(tableName);
        loadChildNodes(element, vObj);
        vObjMap.put(clazz, vObj);
    }

    /**
     * load all of the child nodes into vObj.
     *
     * @param element
     * @param vObj
     */
    private void loadChildNodes(Element element, VObj vObj) {
        NodeList nodeList = element.getChildNodes();
        for (int i = 0; i <= nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            if (!(node instanceof Element)) continue;
            if (node.getNodeName().equals("property")) {
                Property property = getProperty((Element) node);
                vObj.getProperties().add(property);
            }
            if (node.getNodeName().equals("join")) {
                Join join = getJoin((Element) node);
                vObj.getJoins().add(join);
            }
            if (node.getNodeName().equals("ref")) {
                Ref ref = getRef((Element) node);
                vObj.getRefs().add(ref);
            }
        }
    }

    /**
     * get property tag from xml.
     *
     * @param element
     * @return property
     */
    private Property getProperty(Element element) {
        Property property = new Property();
        String name = element.getAttribute("name");
        property.setName(name);
        String column = element.getAttribute("column");
        property.setColumn(column);
        String isPrimaryKey = element.getAttribute("isPrimaryKey");
        property.setPrimaryKey("true".equalsIgnoreCase(isPrimaryKey));
        return property;
    }

    /**
     * get join tag from xml.
     *
     * @param element
     * @return join
     */
    private Join getJoin(Element element) {
        Join join = new Join();
        String name = element.getAttribute("name");
        join.setName(name);
        String joinKey = element.getAttribute("joinKey");
        join.setJoinKey(joinKey);
        String joinType = element.getAttribute("joinType");
        join.setJoinType(joinType);
        String clazz = element.getAttribute("class");
        join.setClazz(clazz);
        boolean isAggregation = "true".equals(element.getAttribute("isAggregation"));
        join.setAggregation(isAggregation);
        return join;
    }

    /**
     * get ref tag from xml.
     *
     * @param element
     * @return ref
     */
    private Ref getRef(Element element) {
        Ref ref = new Ref();
        String name = element.getAttribute("name");
        ref.setName(name);
        String refKey = element.getAttribute("refKey");
        ref.setRefKey(refKey);
        String refType = element.getAttribute("refType");
        ref.setRefType(refType);
        String bean = element.getAttribute("bean");
        ref.setBean(bean);
        String method = element.getAttribute("method");
        ref.setMethod(method);
        String listMethod = element.getAttribute("listMethod");
        ref.setListMethod(listMethod);
        return ref;
    }
}
