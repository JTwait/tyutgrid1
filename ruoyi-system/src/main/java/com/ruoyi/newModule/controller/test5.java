package com.ruoyi.newModule.controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class test5 {

    public static void main(String[] args) {


//        String csvFile = "F://project//Time-Series-Library-noData//results_scenario_csv.csv"; // 替换为你的CSV文件路径
        String csvFile = "F://project//Time-Series-Library-noData//results_Scenario_5.csv"; // 替换为你的CSV文件路径

        Map<String, List<Double>> columnLists = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(csvFile));
            String line;

            // 读取第一行以获取列名
            line = br.readLine();
            String[] headers = line.split(","); // 假设CSV文件的分隔符是逗号
            for (String header : headers) {
                columnLists.put(header.trim(), new ArrayList<>()); // 创建以列名为键的List<Double>
            }

            // 读取剩余的数据行
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); // 假设CSV文件的分隔符是逗号
                for (int i = 0; i < headers.length; i++) {
                    try {
                        columnLists.get(headers[i].trim()).add(Double.parseDouble(data[i].trim()));
                    } catch (NumberFormatException e) {
                        System.out.println("Error parsing double for column '" + headers[i] + "': " + data[i]);
                    }
                }
            }

            br.close();

            // 打印数据以验证
            DecimalFormat decimalFormat = new DecimalFormat("#.###"); // 创建DecimalFormat对象，设置三位小数
            for (Map.Entry<String, List<Double>> entry : columnLists.entrySet()) {
                System.out.println("Column: " + entry.getKey());
                for (Double value : entry.getValue()) {
                    System.out.print(decimalFormat.format(value) + " ");
                }
                System.out.println();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
