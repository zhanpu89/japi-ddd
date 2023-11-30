package ${entityPackageName};

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ${className} implements java.io.Serializable {

    private static final long serialVersionUID = ${serialVersionUID};

<#list columns as column>
    private ${column.columnType} ${column.columnName};
</#list>
}