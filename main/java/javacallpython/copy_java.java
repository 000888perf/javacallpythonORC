package main.java.javacallpython;

import javax.swing.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
/*保存文件
* 调用时候输入可变长度的集合就可以自动保存
* */
public class copy_java {

    String copy_java_path = null;
    public copy_java(ArrayList<String> data) {

        ArrayList<String> List = new ArrayList<>(data);
        
        // 2. 弹出【Windows保存选择窗口】
        JFileChooser fileChooser = new JFileChooser();
        // 设置默认文件名
        fileChooser.setSelectedFile(new File("Api_Test.txt"));
        // 窗口标题
        fileChooser.setDialogTitle("选择文件保存位置");

        // 打开保存对话框
        int option = fileChooser.showSaveDialog(null);
        // 判断是否点击了「保存」按钮
        if (option == JFileChooser.APPROVE_OPTION) {
            // 获取你选中的保存路径 + 文件名
            File saveFile = fileChooser.getSelectedFile();

            // 3. 写入文件
            try (FileWriter writer = new FileWriter(saveFile)) {
                writer.write(List.toString());
                System.out.println("保存成功！");
                System.out.println("保存路径：" + saveFile.getAbsolutePath());
                copy_java_path =  saveFile.getAbsolutePath();
            } catch (IOException e) {
                System.out.println("保存失败：" + e.getMessage());
            }
        } else {
            System.out.println("已取消保存");
        }


        }
    public String path_out(){
        return copy_java_path;
    }
}

