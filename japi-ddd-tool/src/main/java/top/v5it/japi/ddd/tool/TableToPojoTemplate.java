package top.v5it.japi.ddd.tool;

import cn.hutool.core.util.StrUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zhanpu
 * @date 2023/4/11
 */
public class TableToPojoTemplate {

    static String pojoPackageName = "top.v5it.japi.ddd.example.account.entity";

    public static void main(String[] args) throws IOException {
        String url = "jdbc:mysql://10.173.234.101:3306/hoft-platform";
        String user = "root";
        String password = "3wax#EDC1014";
        String outputDir = "/home/bruce/test/pojo";

        Configuration cfg = new Configuration(Configuration.VERSION_2_3_28);
        cfg.setClassForTemplateLoading(TableToPojoTemplate.class, "/");
        Template template = cfg.getTemplate("Pojo-template.java.ftl");

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            List<Map<String, Object>> vos = getTables(conn, "hoft-platform", "root", "tb\\_%");
            for (Map<String, Object> dataModel : vos) {
                dataModel.put("entityPackageName", pojoPackageName);
                dataModel.put("serialVersionUID", System.currentTimeMillis() + "L");
                File outputDirFile = new File(outputDir);
                final Object className = dataModel.get("className");
                FileWriter out = new FileWriter(new File(outputDirFile, className + ".java"));
                template.process(dataModel, out);

                out.flush();
                out.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取表信息
     *
     * @param conn
     * @param catalog
     * @param schemaPattern
     * @param tableNamePattern
     * @return
     */
    public static List<Map<String, Object>> getTables(Connection conn, String catalog, String schemaPattern, String tableNamePattern) throws SQLException {
        final List<Map<String, Object>> vos = new ArrayList<>();

        try (final ResultSet tables = conn.getMetaData().getTables(catalog, schemaPattern, tableNamePattern, new String[]{"TABLE"})) {
            while (tables.next()) {
                final Map<String, Object> vo = new HashMap<>();
                final String tableName = tables.getString("TABLE_NAME");
                final String name = StrUtil.removePrefix(tableName, "tb_");
                final String className = toCamelCase(name, true);
                final List<Column> columns = getTableColumns(conn, tableName);

                vo.put("className", className);
                vo.put("columns", columns);

                vos.add(vo);
            }
        }

        return vos;
    }

    public static List<Column> getTableColumns(Connection conn, String tableName) throws SQLException {
        List<Column> columns = new ArrayList<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(String.format("SELECT * FROM %s WHERE 1 != 1", tableName))) {
            ResultSetMetaData meta = rs.getMetaData();

            int numCols = meta.getColumnCount();
            for (int i = 1; i <= numCols; i++) {
                String columnName = meta.getColumnName(i);
                String columnType = meta.getColumnTypeName(i);
                Column column = new Column(columnName, columnType);
                columns.add(column);
            }
        }

        return columns;
    }

    /**
     * 格式转换，下划线转换驼峰式
     *
     * @param str
     * @param capitalizeFirstLetter 是否首字母大写
     * @return
     */
    private static String toCamelCase(String str, boolean capitalizeFirstLetter) {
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
