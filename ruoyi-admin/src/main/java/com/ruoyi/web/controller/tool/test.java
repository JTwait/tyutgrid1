package com.ruoyi.web.controller.tool;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class test {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/ry-vue";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void main(String[] args) {
        String csvFile = "D://User//Desktop//dky_sys_newwind.csv"; // CSV文件路径

        // 连接数据库
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Reader reader = new FileReader(csvFile)) {

            // 使用Apache Commons CSV解析CSV文件
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withHeader().parse(reader);

            // 准备SQL插入语句
            String sql = "INSERT INTO sys_newwind (date, a, b, c, d, e, f, g, h, power) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(sql);

            // 遍历CSV记录并插入数据库
            for (CSVRecord record : records) {
                pstmt.setString(1, record.get("date"));
                pstmt.setFloat(2, Float.parseFloat(record.get("a")));
                pstmt.setFloat(3, Float.parseFloat(record.get("b")));
                pstmt.setFloat(4, Float.parseFloat(record.get("c")));
                pstmt.setFloat(5, Float.parseFloat(record.get("d")));
                pstmt.setFloat(6, Float.parseFloat(record.get("e")));
                pstmt.setFloat(7, Float.parseFloat(record.get("f")));
                pstmt.setFloat(8, Float.parseFloat(record.get("g")));
                pstmt.setFloat(9, Float.parseFloat(record.get("h")));
                pstmt.setFloat(10, Float.parseFloat(record.get("power")));

                pstmt.addBatch();
            }

            // 执行批量插入
            pstmt.executeBatch();
            System.out.println("数据导入完成！");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}