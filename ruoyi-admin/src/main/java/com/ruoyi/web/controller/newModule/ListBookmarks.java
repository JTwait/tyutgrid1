package com.ruoyi.web.controller.newModule;

import org.docx4j.TraversalUtil;
import org.docx4j.finders.RangeFinder;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart;
import org.docx4j.wml.*;

import java.io.File;
import java.util.List;

public class ListBookmarks {
    public static void main(String[] args) throws Exception {
        String wordFilePath = "F://Users//lenovo//Desktop//电力交易合同.docx";
        String newWordFilePath = "F://Users//lenovo//Desktop//电力交易合同_new.docx"; // 新文档的路径

        WordprocessingMLPackage wordMLPackage = WordprocessingMLPackage.load(new File(wordFilePath));

        // 提取正文
        MainDocumentPart mainDocumentPart = wordMLPackage.getMainDocumentPart();
        Document doc = mainDocumentPart.getContents();
        Body body = doc.getBody();
        ObjectFactory factory = new ObjectFactory();

        // 获取段落
        List<Object> paragraphs = body.getContent();

        // 要插入的数据
        String data = "2024";

        // 提取书签并获取书签的游标
        RangeFinder rt = new RangeFinder("CTBookmark", "CTMarkupRange");
        new TraversalUtil(paragraphs, rt);

        // 遍历书签
        boolean found = false;
        for (CTBookmark bm : rt.getStarts()) {
            if ("year1".equals(bm.getName())) { // 检查书签名称是否匹配
                P p = (P) bm.getParent(); // 获取包含书签的段落
                R r = factory.createR(); // 创建一个新的Run
//                r.setT(data); // 设置Run的文本内容
                p.getContent().clear(); // 清除段落内容
                p.getContent().add(r); // 添加新的Run到段落
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("未找到名为 'year1' 的书签");
        } else {
            wordMLPackage.save(new File(newWordFilePath)); // 保存为新文档
            System.out.println("数据已插入书签，并保存为新文档");
        }
    }
}