package main.java.javacallpython;

import java.io.BufferedReader;//按规则读取数据流，缓存读取以及按行读取
import java.io.InputStreamReader;//用于处理python的返回值
import java.util.ArrayList;
import java.util.logging.Logger;//用于tyr报错
//py文件最好不要带inpurt，因为传数据很麻烦，需要的参数在打开的时候就传入

/*
* 调用py脚步
* 实现通用调用py脚本
* 只需要地址和n个数量的参数就可以调用并且使用一个类内部的可变字符串进行内容存储
* 调用就可以获取输出内容
* */

public class javacallpython {

//    String API_KEY;
//    String SECRET_KEY;
//    String token_url;//网址
//
//    String gettoken;//token返回值

    String pyout = null;

    ArrayList<String> data = new ArrayList<>();//创建不定长数据;//创建数组
    public javacallpython() {
        //API_KEY = "uYfIjXV6XRi9ZLtRBm6jA4x1";
        //SECRET_KEY = "gXnGLyF27JaXHdVLW6B47jede80Sfecr";
        //token_url = "https://aip.baidubce.com/oauth/2.0/token";


    }

    //5个参数加地址
    public String inputpy(String path,String data_1,String data_2,String data_3,String data_4,String data_5) {
        data_inti();
        String pyout = null;
        try {

            // 1. 构建命令：python 脚本路径 参数(可选)
            String[] cmd = {"python",path,data_1,data_2,data_3,data_4,data_5};

            //2,输入参数
            pyout = pushpython(cmd);//调用py脚本

            //返回token
            return pyout;
        }
        catch (Exception e) {
            Logger logger = Logger.getLogger(getClass().getName());
            logger.severe("错误信息"+e);
        }
        //返回数值
        return pyout;
    }

    //4个参数加地址
    public String inputpy(String path,String data_1,String data_2,String data_3,String data_4) {
        data_inti();
        String pyout = null;
        try {

            // 1. 构建命令：python 脚本路径 参数(可选)
            String[] cmd = {"python",path,data_1,data_2,data_3,data_4};

            //2,输入参数
            pyout = pushpython(cmd);//调用py脚本

            //返回token
            return pyout;
        }
        catch (Exception e) {
            Logger logger = Logger.getLogger(getClass().getName());
            logger.severe("错误信息"+e);
        }

        //返回pyout
        return pyout;
    }

    //3个参数加地址
    public String inputpy(String path,String data_1,String data_2,String data_3) {
        data_inti();
        String pyout = null;
        try {

            // 1. 构建命令：python 脚本路径 参数(可选)
            String[] cmd = {"python",path,data_1,data_2,data_3};

            //2,输入参数
            pyout = pushpython(cmd);//调用py脚本

            //返回token
            return pyout;
        }
        catch (Exception e) {
            Logger logger = Logger.getLogger(getClass().getName());
            logger.severe("错误信息"+e);
        }

        //返回pyout
        return pyout;
    }

    //2个参数加地址
    public String inputpy(String path,String data_1,String data_2) {
        data_inti();
        String pyout = null;
        try {

            // 1. 构建命令：python 脚本路径 参数(可选)
            String[] cmd = {"python",path,data_1,data_2};

            //2,输入参数
            pyout = pushpython(cmd);//调用py脚本

            //返回token
            return pyout;
        }
        catch (Exception e) {
            Logger logger = Logger.getLogger(getClass().getName());
            logger.severe("错误信息"+e);
        }

        //返回pyout
        return pyout;
    }

    //1个参数加地址
    public String inputpy(String path,String data_1) {
        data_inti();
        pyout = null;
        try {

            // 1. 构建命令：python 脚本路径 参数(可选)
            String[] cmd = {"python",path,data_1};

            //2,输入参数
            pyout = pushpython(cmd);//调用py脚本

            //返回token
            return pyout;
        }
        catch (Exception e) {
            Logger logger = Logger.getLogger(getClass().getName());
            logger.severe("错误信息"+e);
        }
        //返回pyout
        return pyout;

    }

    //调用脚本
    public String pushpython(String[] cmd){
        try{
            Process process = Runtime.getRuntime().exec(cmd);

            // 3. 执行命令
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), "GBK")
            );

            //读取返回值
            String line;
            while ((line = reader.readLine()) != null) {
                pyout = parsepy(line);
            }

            // 等待py脚本执行完成
            process.waitFor();
            //关闭py脚本
            reader.close();
        } catch (Exception e) {
          Logger logger = Logger.getLogger(getClass().getName());
          logger.severe("错误信息"+e);}
        return pyout;
    }

    //解析返回值
    public String parsepy(String line) {
        String pyout = null;
        String[] parts = line.split("[，,]");
        switch (parts[0].trim()) {
            //请求成功
            case "201" -> {
                System.out.println(parts[0] + "," + parts[1]);data_set(parts[1]);
            }

            //正在处理请求
            case "202" -> {
                System.out.println(parts[0] + "," + parts[1]); data_set(parts[1]);
            }

            //脚本返回值
            case "226" -> {
                System.out.println(parts[0] + "," + parts[1]);pyout = parts[1];data_set(parts[1]);
            }

            //客户端输入参数错误
            case "400" -> {
                System.out.println(parts[0] + "," + parts[1]); data_set(parts[1]);
            }

        }



        return pyout;
    }

    //存py输出数据
    public void data_set(String set_data){

        data.add(set_data);//添加元素
    }

    //清空py数据
    public void data_inti(){
        data.clear();//清除数据
    }

    //返回py数据长度
    public int data_long(){
        return data.size();
    }

}

