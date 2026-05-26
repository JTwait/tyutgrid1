package com.ruoyi.web.controller.newModule;

import java.util.Arrays;
import com.mathworks.engine.*;

public class MatlabEngineExamples {
    public static void main(String[] args){

//        String libraryPath = System.getProperty("java.library.path");
//        System.out.println("java.library.path: " + libraryPath);

        try {
            MatlabEngine engine = MatlabEngine.startMatlab();

            engine.eval("disp('Hello from Matlab!')");

            engine.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
