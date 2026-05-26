package com.ruoyi.newModule.util;

import com.ruoyi.newModule.domain.ModuleWind;
import com.ruoyi.newModule.service.IModuleWindService;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
 
public class CSVWriter {
    public static void writeToCSV(List<List<String>> data, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (List<String> row : data) {
                String csvRow = String.join(",", row);
                writer.write(csvRow);
                writer.newLine();
            }
        }
    }


 
    public static void main(String[] args) throws IOException {
//        List<List<String>> data = Arrays.asList(
//                Arrays.asList("Name", "Age", "Country"),
//                Arrays.asList("Alice", "30", "USA"),
//                Arrays.asList("Bob", "25", "UK")
//        );
//

        IModuleWindService iModuleWindService = new IModuleWindService() {
            @Override
            public ModuleWind selectModuleWindById(Integer id) {
                return null;
            }

            @Override
            public List<ModuleWind> selectModuleWindList(ModuleWind moduleWind) {
                return null;
            }

            @Override
            public int insertModuleWind(ModuleWind moduleWind) {
                return 0;
            }

            @Override
            public int updateModuleWind(ModuleWind moduleWind) {
                return 0;
            }

            @Override
            public int deleteModuleWindByIds(Integer[] ids) {
                return 0;
            }

            @Override
            public int deleteModuleWindById(Integer id) {
                return 0;
            }
        };

        List<Double> list = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            ModuleWind moduleWind = iModuleWindService.selectModuleWindById(i);
            Double wind1 = moduleWind.getWind1();
            list.add(wind1);
        }

//        writeToCSV(list, "output.csv");
    }
}