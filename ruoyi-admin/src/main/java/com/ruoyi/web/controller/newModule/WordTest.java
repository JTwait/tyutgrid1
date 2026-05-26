package com.ruoyi.web.controller.newModule;

import org.docx4j.TraversalUtil;
import org.docx4j.dml.wordprocessingDrawing.Inline;
import org.docx4j.finders.RangeFinder;
import org.docx4j.jaxb.Context;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.openpackaging.parts.WordprocessingML.BinaryPartAbstractImage;
import org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart;
import org.docx4j.org.apache.poi.util.IOUtils;
import org.docx4j.wml.*;
 
import javax.xml.bind.JAXBElement;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
public class WordTest {
    public static void main(String[] args) throws Exception {
        String wordFilePath = "F://Users//lenovo//Desktop//电力交易合同.docx";
        WordprocessingMLPackage wordMLPackage = load(wordFilePath);
 
        // 提取正文
        MainDocumentPart main = wordMLPackage.getMainDocumentPart();
        Document doc = main.getContents();
        Body body = doc.getBody();
 
        // 获取段落
        List<Object> paragraphs  = body.getContent();
 
        // 提取书签并获取书签的游标
        RangeFinder rt = new RangeFinder("CTBookmark", "CTMarkupRange");
        new TraversalUtil(paragraphs, rt);
 
        // 遍历书签
        for (CTBookmark bm : rt.getStarts()) {
            System.out.println("name:"+bm.getName());
            // 替换image
//            if ("sign".equals(bm.getName())){
//                addImage(wordMLPackage, bm);
//                break;
//            }
        }
 
        save(wordMLPackage,wordFilePath);
    }
 
//    public static void addImage(WordprocessingMLPackage wPackage,CTBookmark bm) throws Exception{
//        P p = (P) (bm.getParent());
//        ObjectFactory factory = Context.getWmlObjectFactory();
//        R run = factory.createR();
//
//        // 读入图片并转化为字节数组，因为docx4j只能字节数组的方式插入图片
//        // byte[] bytes = IOUtils.toByteArray(new FileInputStream("图片文件路径"));
//        byte[] bytes = getFileBytes("图片文件路径");
//        // 开始创建一个行内图片
//        BinaryPartAbstractImage imagePart = BinaryPartAbstractImage.createImagePart(wPackage, bytes);
//        // 最后一个是限制图片的宽度，缩放的依据
//        Inline inline = imagePart.createImageInline(null, null, 0, 1, false, 0);
//        // 构建绘图
//        Drawing drawing = factory.createDrawing();
//        // 加入图片段落
//        drawing.getAnchorOrInline().add(inline);
//        run.getContent().add(drawing);
//        // 清理书签所在数据
//        // p.getContent().clear();
//        // 加入图片信息
//        p.getContent().add(run);
//    }
//
//    /**
//     * 构建文件
//     */
//    public static WordprocessingMLPackage build() throws Exception{
//        return WordprocessingMLPackage.createPackage();
//    }
//
    /**
     * 读取存在的word文件
     * @param wordFilePath word文件路径
     */
    public static WordprocessingMLPackage load(String wordFilePath) throws Exception{
        return WordprocessingMLPackage.load(new File(wordFilePath));
    }

    /**
     * 保存
     * @param wordMLPackage word
     */
    public static void save(WordprocessingMLPackage wordMLPackage,String wordFilePath) throws Exception{
        wordMLPackage.save(new File(wordFilePath));
    }

//    public static byte[] getFileBytes(String filePath) throws Exception{
//        File file = new File(filePath);
//        if(!file.exists()){
//            throw new Exception("文件不存在!");
//        }
//
//        byte[] data = null;
//        try(FileInputStream fis = new FileInputStream(file);ByteArrayOutputStream baos = new ByteArrayOutputStream()){
//            int len;
//            byte[] buffer = new byte[1024];
//            while ((len = fis.read(buffer)) != -1) {
//                baos.write(buffer, 0, len);
//            }
//            data = baos.toByteArray();
//        }
//        return data;
//    }
}