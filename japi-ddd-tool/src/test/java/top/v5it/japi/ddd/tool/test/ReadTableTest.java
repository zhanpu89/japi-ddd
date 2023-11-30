package top.v5it.japi.ddd.tool.test;

import cn.hutool.core.util.StrUtil;
import org.junit.Test;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zhanpu
 * @date 2023/4/17
 */
public class ReadTableTest {

    String url = "jdbc:mysql://10.173.234.101:3306/hoft-platform";
    String user = "root";
    String password = "3wax#EDC1014";

    @Test
    public void readTable() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            DatabaseMetaData metaData = conn.getMetaData();
            final ResultSet tables = metaData.getTables("hoft-platform", "root", "tb_%", new String[]{"TABLE"});
            while (tables.next()) {
                final String table_name = tables.getString("TABLE_NAME");
                final String name = StrUtil.removePrefix(table_name, "tb_");
                final String className = toCamelCase(name, true);
                final String table_type = tables.getString("TABLE_TYPE");
                final String remarks = tables.getString("REMARKS");
                System.out.println(table_name + " " + table_type + " " + remarks);
//                final List<Map<String, Object>> mapList = readColumn(metaData, table_name);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<Map<String, Object>> readColumn(DatabaseMetaData metaData, String tableName) {
        List<Map<String, Object>> properties = new ArrayList<>();
        try {
            ResultSet columns = metaData.getColumns("hoft-platform", "root", tableName, null);
            while (columns.next()) {
                Map<String, Object> property = new HashMap<>();
                String columnName = columns.getString("COLUMN_NAME");
                String propertyName = toCamelCase(columnName, false);
                boolean isPrimaryKey = columns.getBoolean("IS_AUTOINCREMENT");

                property.put("name", propertyName);
                property.put("column", columnName);
                property.put("isPrimaryKey", isPrimaryKey);

                properties.add(property);
            }
        } catch (Exception e) {

        }
        return properties;
    }

    private String toCamelCase(String str, boolean capitalizeFirstLetter) {
        StringBuilder sb = new StringBuilder();
        boolean shouldCapitalize = capitalizeFirstLetter;
        for (char c : str.toCharArray()) {
            if (c == '_') {
                shouldCapitalize = true;
            } else {
                sb.append(shouldCapitalize ? Character.toUpperCase(c) : c);
                shouldCapitalize = false;
            }
        }
        return sb.toString();
    }
}
