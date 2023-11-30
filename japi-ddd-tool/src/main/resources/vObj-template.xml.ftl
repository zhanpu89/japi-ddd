<?xml version="1.0" encoding="UTF-8"?>
<vobjs>
    <#list vos as vo>
        <vo class="${vo.voPackageName}.${vo.className?cap_first}" tableName="${vo.tableName}">
            <#list vo.properties as property>
                <property name="${property.name}" column="${property.column}"<#if property.isPrimaryKey> isPrimaryKey="true"</#if>/>
            </#list>
        </vo>
    </#list>
</vobjs>