package main.java.javacallpython;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetAdapter;
import java.awt.dnd.DropTargetDropEvent;
import java.io.File;
import java.util.List;
/*
* 创建窗口
* */
public class javapage extends JFrame {//通过继承的方式直接创建一个类
    public JComboBox<String> Api_Key;
    public JComboBox<String> Secret_Key;
    public JComboBox<String> Token_Url;
    public JComboBox<String> Out_Url;
    public JComboBox<String> Token;
    public JComboBox<String> path;

    public JButton showBtn;//按钮
    public JButton showBtn_2;//按钮
    public JButton showBtn_3;//按钮
    public JButton showBtn_4;//按钮



    public JTextArea outputArea;//对话框
    public JTextArea outputArea_token;//对话框tokrn
    public JTextArea outputArea_path;//对话框
    public JScrollPane scrollPane;//带有滚动条的容器

    public JLabel imageLabel;//放入图片并且显示图片
    public JTextArea pathTextArea;//显示路径的对话框

    // 保存当前拖拽的图片文件，窗口缩放时重新渲染
    public File currentImageFile;

    //创建组件
    public void Component(){

        String[] Api_Key_options = {"uYfIjXV6XRi9ZLtRBm6jA4x1"};
        Api_Key = new JComboBox<>(Api_Key_options);
        Api_Key.setEditable(true); // 关键：允许手动输入文字
        Api_Key.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体

        String[] Secret_Key_options = {"gXnGLyF27JaXHdVLW6B47jede80Sfecr"};
        Secret_Key = new JComboBox<>(Secret_Key_options);
        Secret_Key.setEditable(true); // 关键：允许手动输入文字
        Secret_Key.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体

        String[] Token_Url_options = {"https://aip.baidubce.com/oauth/2.0/token"};
        Token_Url = new JComboBox<>(Token_Url_options);
        Token_Url.setEditable(true); // 关键：允许手动输入文字
        Token_Url.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体

        String[] Out_Url_options = {"https://aip.baidubce.com/rest/2.0/ocr/v1/general_basic"};
        Out_Url = new JComboBox<>(Out_Url_options);
        Out_Url.setEditable(true); // 关键：允许手动输入文字
        Out_Url.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体

        //已经被弃用
//        String[] Token_options = {""};
//        Token = new JComboBox<>(Token_options);
//        Token.setEditable(true); // 关键：允许手动输入文字
//        Token.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体
//
//        String[] Path_options = {""};
//        path = new JComboBox<>(Path_options);
//        path.setEditable(true); // 关键：允许手动输入文字
//        path.setFont(new Font("微软雅黑", Font.PLAIN, 14));//设置字体

        /////////////////////////////
        //按钮
        showBtn = new JButton("点击显示内容");
        showBtn.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        /// /////////////////////////
        //底部输出文本框
        outputArea = new JTextArea(4, 30);//高度和宽度
        outputArea.setEditable(false); // 输出框禁止编辑
        outputArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        outputArea.setLineWrap(true);  // 自动换行
        scrollPane = new JScrollPane(outputArea); // 带滚动条

        outputArea_token = new JTextArea(1, 1);//高度和宽度
        outputArea_token.setEditable(false); // 输出框禁止编辑
        outputArea_token.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        outputArea_token.setLineWrap(true);  // 自动换行

        outputArea_path = new JTextArea(1, 1);//高度和宽度
        outputArea_path.setEditable(false); // 输出框禁止编辑
        outputArea_path.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        outputArea_path.setLineWrap(true);  // 自动换行

        //按钮
        showBtn = new JButton("获取token");showBtn.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        showBtn_2 = new JButton("转化图片");showBtn_2.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        showBtn_3 = new JButton("上传数据");showBtn_3.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        showBtn_4 = new JButton("保存文件");showBtn_4.setFont(new Font("微软雅黑", Font.PLAIN, 14));

    }

    //配置组件
    public javapage() {
        //设置窗口大小
        setTitle("Orc识别...");
        setSize(545, 550);//窗口大小
        setDefaultCloseOperation(EXIT_ON_CLOSE);//x的作用
        setLocationRelativeTo(null);//自动居中
        setResizable(false);//固定窗口大小

        // 1. 设置布局
        GridBagLayout layout = new GridBagLayout();
        setLayout(layout);
        setLayout(null);//开启自由模式

        /// //////////////////
        imageLabel = new JLabel("请将图片拖拽到此区域", SwingConstants.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        imageLabel.setFont(new Font("微软雅黑", Font.PLAIN, 18));

        // 底部路径
        pathTextArea = new JTextArea(3, 50);
        pathTextArea.setEditable(false);
        pathTextArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        // ========== 窗口大小改变监听：自动重绘图片 ==========
        imageLabel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                if (currentImageFile != null) {
                    renderImage(currentImageFile);
                }
            }
        });

        // 拖拽逻辑
        new DropTarget(this, DnDConstants.ACTION_COPY, new DropTargetAdapter() {

            public void drop(DropTargetDropEvent dtde) {
                try {//将拖入的文件转换成java可以使用的列表
                    dtde.acceptDrop(DnDConstants.ACTION_COPY);//接收图片
                    //获取文件列表
                    java.util.List<File> fileList = (List<File>) dtde.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);

                    if (fileList.isEmpty()) return;

                    File imgFile = fileList.get(0);//获取第一个文件
                        String name = imgFile.getName().toLowerCase();
                    boolean isImg = name.matches(".*\\.(jpg|jpeg|png|gif|bmp)$");//判断文件格式

                    if (!isImg) {
                        outputArea.append("❌ 请拖拽 jpg/png/gif/bmp 图片");
                        clearImage();
                        dtde.dropComplete(true);
                        return;
                    }

                    // 记录当前图片文件 + 渲染
                    currentImageFile = imgFile;
                    renderImage(imgFile);//显示图片
                    outputArea.append("\n地址为："+imgFile.getAbsolutePath());//使用append方法是添加内容，
                    outputArea_path.setText(imgFile.getAbsolutePath());//使用setText是直接赋值

                } catch (Exception ex) {
                    ex.printStackTrace();
                    outputArea.append("\n读取图片失败");
                }
                dtde.dropComplete(true);

            }
        });
        /// ///////////////

        Component();

        //输入栏
        int x = 100;int y = 25 ;int jg = 10;int xx = 200;int yy = 25;
        Api_Key.setBounds(x, jg, xx, yy);add(Api_Key);
        Secret_Key.setBounds(x, (y + jg) +jg, xx, yy);add(Secret_Key);
        Token_Url.setBounds(x, (y+jg)*2+jg, xx, yy);add(Token_Url);
        Out_Url.setBounds(x, (y+jg)*3+jg, xx, yy);add(Out_Url);
        outputArea_token.setBounds(x, (y+jg)*4+jg, xx, yy);add(outputArea_token);
        outputArea_path.setBounds(x, (y+jg)*5+jg, xx, yy);add(outputArea_path);

        //标签
        x = 20;y = 25 ;jg = 10;xx = 100;yy = 25 ;
        JLabel binApi_Key = new JLabel("Api_Key");binApi_Key.setBounds(x, jg, xx, yy);add(binApi_Key);
        JLabel binSecret_Key = new JLabel("Secret_Key");binSecret_Key.setBounds(x, (y + jg) +jg, xx, yy);add(binSecret_Key);
        JLabel binToken_Url = new JLabel("Token_Url");binToken_Url.setBounds(x, (y+jg)*2+jg, xx, yy);add(binToken_Url);
        JLabel binOut_Url = new JLabel("Out_Url");binOut_Url.setBounds(x, (y+jg)*3+jg, xx, yy);add(binOut_Url);
        JLabel binToken = new JLabel("Token");binToken.setBounds(x, (y+jg)*4+jg, xx, yy);add(binToken);
        JLabel binpath = new JLabel("path");binpath.setBounds(x, (y+jg)*5+jg, xx, yy);add(binpath);

        //按钮
        x = 20;y = 195 ;jg = 70;xx = 100;yy = 25 ;
        showBtn.setBounds(x, (y + 10) +10, xx, yy);add(showBtn);
        showBtn_2.setBounds(x+ (jg + 50 + 10), (y + 10) +10, xx, yy);add(showBtn_2);
        showBtn_3.setBounds(x+(jg+50+10)*2, (y + 10) +10, xx, yy);add(showBtn_3);
        showBtn_4.setBounds(x+(jg+50+10)*3, (y + 10) +10, xx, yy);add(showBtn_4);

        //底部对话框
        x = 20;y = 225 ;jg = 10;xx = 490;yy = 251 ;
        scrollPane.setBounds(x, (y + jg) +jg, xx, yy);add(scrollPane);

        //显示图片窗口
        x = 300;y = 0 ;jg = 10;xx = 200;yy = 200 ;
        imageLabel.setBounds(x+jg, jg, xx, yy);add(imageLabel);






    }

    //图片跟随窗口大小
    private void renderImage(File imgFile) {
        ImageIcon originIcon = new ImageIcon(imgFile.getAbsolutePath());
        Image originImg = originIcon.getImage();

        int labelW = imageLabel.getWidth() - 30;
        if (labelW < 100) labelW = 100;

        int srcW = originImg.getWidth(null);
        int srcH = originImg.getHeight(null);
        if (srcW <= 0 || srcH <= 0) return;

        // 等比例缩放
        double scale = (double) labelW / srcW;
        int tarH = (int) (srcH * scale);

        Image scaleImg = originImg.getScaledInstance(labelW, tarH, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaleImg));
        imageLabel.setText("");
    }

    //窗口初始化
    private void clearImage() {
        currentImageFile = null;
        imageLabel.setIcon(null);
        imageLabel.setText("请将图片拖拽到此区域");
    }

    //测试类
    public static void main(String[] args) {
        // 开启美化外观
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new Function().setVisible(true));//swing线程启动窗口
    }
    //Function cal = new Function();
}