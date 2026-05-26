package com.ruoyi.newModule.util;

import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class ExportDataToCsv {
    public static void main(String[] args) {

        String tableName = "pv_1";
        String fileName = "data";
        String url = "jdbc:mysql://localhost:3306/ry-vue";
        String user = "root";
        String password = "root";
        String query = "SELECT * FROM " + tableName;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query);
             FileWriter writer = new FileWriter(fileName + ".csv")) {

            // 获取结果集的元数据
            ResultSetMetaData metaData = resultSet.getMetaData();
            // 获取列数
            int columnCount = metaData.getColumnCount();

            // 写入表头
            for (int i = 1; i <= columnCount; i++) {
                writer.append(metaData.getColumnName(i));
                if (i < columnCount) {
                    writer.append(",");
                }
            }
            // 添加换行符，开始写入数据
            writer.append("\n");

            // 写入数据
            while (resultSet.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    writer.append(resultSet.getString(i));
                    if (i < columnCount) {
                        writer.append(",");
                    }
                }
                // 添加换行符，开始新的一行
                writer.append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}