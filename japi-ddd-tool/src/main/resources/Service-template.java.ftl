package ${servicePackageName};

import ${entityPackageName};
import java.util.List;

public interface ${className} {

    String SERVICE_NAME = "${serviceName}";

    /**
    * 根据主键查找
    *
    * @param id
    * @return
    */
    ${entityName} searchById(Long id);

    /**
    * 修改
    *
    * @param entity
    */
    void modify(${entityName} entity);

    /**
    * 新增
    *
    * @param entity
    */
    void add(${entityName} entity);

    /**
    * 批量新增或修改，不存在新增，存在则修改
    *
    * @param entities
    */
    void batch(List<${entityName}> entities);

}