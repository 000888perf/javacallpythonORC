import main.java.javacallpython.Function;
import main.java.javacallpython.javacallpython;

import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        javacallpython cal = new javacallpython();
        int mode = 1;
        if (mode == 0 )
        {
            System.out.println("获取token\n");
            String path_token = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\inputtoken.py";
            String API_KEY = "uYfIjXV6XRi9ZLtRBm6jA4x1";
            String SECRET_KEY = "gXnGLyF27JaXHdVLW6B47jede80Sfecr";
            String token_url = "https://aip.baidubce.com/oauth/2.0/token";
            String pyout_token = cal.inputpy(path_token, API_KEY, SECRET_KEY, token_url);
            System.out.println("接收py_tokrn返回值为：" + pyout_token);

            System.out.println("转换base64格式\n");
            String path_base64 = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\getbase64.py";
            String java_outpath = "\"C:\\Users\\Administrator\\Desktop\\23466769-538892e1c632454f.jpg\"";
            String pyout_base64 = cal.inputpy(path_base64, java_outpath);
            System.out.println("接收py_base64返回值为：" + pyout_base64);

            System.out.println("上传数据，获取返回值\n");
            String requests = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\inputrequests.py";
            cal.inputpy(requests, pyout_token, pyout_base64);
        }

        try {//先启动界面，后面再搞
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new Function().setVisible(true));//swing线程启动窗口

    }


}
