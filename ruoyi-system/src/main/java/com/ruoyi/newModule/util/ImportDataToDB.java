package com.ruoyi.newModule.util;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

public class ImportDataToDB {

    // 数据库配置
    private static final String DB_URL = "jdbc:mysql://localhost:3306/yunpower_collect?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    // CSV文件路径
    private static final String CSV_FILE_PATH = "D:/project/java/RuoYi-Vue-master/ruoyi-system/wind_power_data.csv";

    public static void main(String[] args) {
        ImportDataToDB importer = new ImportDataToDB();
        importer.importData();
    }

    public void importData() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        BufferedReader br = null;

        try {
            // 1. 加载MySQL驱动（JDK8兼容写法）
            Class.forName("com.mysql.jdbc.Driver");

            // 2. 建立数据库连接
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("数据库连接成功！");

            // 3. 创建表（如果不存在）
            createTableIfNotExists(conn);

            // 4. 准备SQL语句
            String sql = "INSERT INTO day_20260324 (id, variable_name, save_time, data_value) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            // 5. 读取CSV文件并导入数据
            br = new BufferedReader(new InputStreamReader(new FileInputStream(CSV_FILE_PATH), "UTF-8"));
            String line;
            int count = 0;
            int batchSize = 100;
            boolean isFirstLine = true;

            // 设置日期格式为北京时间
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));

            // 关闭自动提交，使用批量处理提高性能
            conn.setAutoCommit(false);

            while ((line = br.readLine()) != null) {
                // 跳过表头
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // 解析CSV行
                String[] fields = parseCSVLine(line);
                if (fields.length != 4) {
                    System.out.println("跳过无效行: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(fields[0].trim());
                    String variableName = fields[1].trim();

                    // 解析时间为北京时间
                    java.util.Date utilDate = sdf.parse(fields[2].trim());
                    Timestamp saveTime = new Timestamp(utilDate.getTime());
                    double dataValue = Double.parseDouble(fields[3].trim());

                    // 设置参数
                    pstmt.setInt(1, id);
                    pstmt.setString(2, variableName);
                    pstmt.setTimestamp(3, saveTime);
                    pstmt.setDouble(4, dataValue);

                    // 添加到批处理
                    pstmt.addBatch();
                    count++;

                    // 每batchSize条数据提交一次
                    if (count % batchSize == 0) {
                        pstmt.executeBatch();
                        conn.commit();
                        System.out.println("已导入 " + count + " 条数据");
                    }

                } catch (Exception e) {
                    System.err.println("导入数据失败: " + line);
                    e.printStackTrace();
                    conn.rollback();
                    throw e;
                }
            }

            // 提交剩余的数据
            pstmt.executeBatch();
            conn.commit();

            System.out.println("数据导入完成！共导入 " + count + " 条数据");

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL驱动加载失败，请检查是否已添加mysql-connector-java依赖");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("数据库操作失败");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
                if (br != null) br.close();
            } catch (SQLException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 解析CSV行
     */
    private String[] parseCSVLine(String line) {
        String[] fields = line.split(",");
        for (int i = 0; i < fields.length; i++) {
            String field = fields[i];
            if (field.startsWith("\"") && field.endsWith("\"")) {
                fields[i] = field.substring(1, field.length() - 1);
            }
        }
        return fields;
    }

    /**
     * 创建数据表（如果不存在）
     */
    private void createTableIfNotExists(Connection conn) throws SQLException {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS day_20260324 (" +
                "id INT PRIMARY KEY," +
                "variable_name VARCHAR(100) NOT NULL," +
                "save_time DATETIME NOT NULL," +
                "data_value DOUBLE NOT NULL," +
                "INDEX idx_save_time (save_time)," +
                "INDEX idx_variable_name (variable_name)" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='风电有功功率数据表'";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("数据表创建成功（或已存在）");
        }
    }
}
