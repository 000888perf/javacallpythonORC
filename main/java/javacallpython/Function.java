package main.java.javacallpython;


import javax.swing.*;
import java.awt.event.ActionEvent;

/*实现四个按钮的功能
保存的时候可以显示系统窗口
*/

public class Function extends javapage {
    javacallpython cal = new javacallpython();//用于调用py脚本

    //初始化参数
    String pyout_url = "https://aip.baidubce.com/rest/2.0/ocr/v1/general_basic";//apiopen网址
    String pyout_token = "";//存放数据
    String pyout_base64 = "";

    public Function() {
        //获取token
        showBtn.addActionListener((ActionEvent e) -> {
            System.out.println("获取token");
            outputArea.append("\n获取token");
            String path_token = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\inputtoken.py";
            String API_KEY = "uYfIjXV6XRi9ZLtRBm6jA4x1";
            String SECRET_KEY = "gXnGLyF27JaXHdVLW6B47jede80Sfecr";
            String token_url = "https://aip.baidubce.com/oauth/2.0/token";
            pyout_token = cal.inputpy(path_token, API_KEY, SECRET_KEY, token_url);

            System.out.println("接收py_tokrn返回值为：" + pyout_token);
            outputArea.append("\n获取的token为"+pyout_token);
            outputArea_token.append(pyout_token);
        });

        // 转化图片格式
        showBtn_2.addActionListener((ActionEvent e) -> {

            String path_base64 = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\getbase64.py";
            String java_outpath = outputArea_path.getText().toString();
            if (!java_outpath.isEmpty()){

                System.out.println("\n转换base64格式\n");
                outputArea.append("\n正在转换base64格式");
                pyout_base64 = cal.inputpy(path_base64, java_outpath);
                System.out.println("\n接收py_base64地址为：" + pyout_base64);
                outputArea.append("\n转化图片成功")

                ;}
            else {
                outputArea.append("\n地址为空");
                System.out.println("地址为空");
            }
        });

        // 上传数据到api
        showBtn_3.addActionListener((ActionEvent e) -> {
            if (!pyout_token.isEmpty()&&!pyout_base64.isEmpty()) {
                System.out.println("上传数据，获取返回值");
                String requests = "E:\\Java_neo\\JavaCallPython\\src\\main\\python\\javacallpython\\cal\\inputrequests.py";
                outputArea.append(cal.inputpy(requests,pyout_url,pyout_token));
                int i = cal.data_long();//获取识别内容，data_long是在调用py脚本的函数里面的一个可变列表
                for (int num = i; num > 0; num--) {
                    outputArea.append("\n返回内容为：" + cal.data.get(i - num));
                    }
                }
            else{
                outputArea.append("\n格式错误");
            }




        });

        // 保存数据
        showBtn_4.addActionListener((ActionEvent e) -> {
            outputArea.append("\n正在执行保存");
            copy_java path = new copy_java(cal.data);//创建实例的时候就会启动保存
            outputArea.append("\n保存成功");
            outputArea.append("\n地址为："+path.path_out());//获取函数内部的地址
        });
    }
}
