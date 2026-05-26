package com.ruoyi.newModule.controller;

import java.io.File;

public class test2 {

    public static void main(String[] args) {
        File file = new File("C:/Users/lenovo/Desktop/1.csv");
//        if (file.exists()) {
//            System.out.println("文件存在。");
//        } else {
//            System.out.println("文件不存在。");
//        }
//
//        File file = new File("path_to_file");

        boolean deleted = file.delete();  // 尝试删除文件

        if (deleted) {
            System.out.println("文件删除成功！");
        } else {
            System.out.println("文件删除失败。");
        }
    }
}
