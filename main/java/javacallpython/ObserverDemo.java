package main.java.javacallpython;

import java.util.ArrayList;
import java.util.List;

// 观察者接口
interface Observer {
    void update(int data);
}

// 被观察者(主题)接口
interface Subject {
    void addObserver(Observer o);//订阅观察者
    void removeObserver(Observer o);//注册观察者
    void notifyAllObserver();
}

// 具体被观察者
class DataSubject implements Subject {
    private final List<Observer> observerList = new ArrayList<>();//存放观察者列表
    private int num;

    // 修改数据并自动推送通知
    public void setNum(int num) {//
        this.num = num;
        notifyAllObserver();
    }

    @Override
    public void addObserver(Observer o) {//注册观察者
        observerList.add(o);
    }

    @Override
    public void removeObserver(Observer o) {//订阅观察者
        observerList.remove(o);
    }

    @Override
    public void notifyAllObserver() {//通知观察者
        for (Observer o : observerList) {
            o.update(num);
        }
    }
}

// 观察者A
class ObserverA implements Observer {//通过继承Observer来获取方法
    @Override
    public void update(int data) {
        System.out.println("观察者A 收到更新：" + data);
    }
}

// 观察者B
class ObserverB implements Observer {
    @Override
    public void update(int data) {
        System.out.println("观察者B 收到更新：" + data);
    }
}

// 测试主类
public class ObserverDemo {
    public static void main(String[] args) {
        // 创建被观察者
        DataSubject subject = new DataSubject();

        // 创建观察者
        ObserverA a = new ObserverA();
        ObserverB b = new ObserverB();

        // 注册
        subject.addObserver(a);
        subject.addObserver(b);

        System.out.println("===== 第一次数据变更 =====");
        subject.setNum(100);

        System.out.println("\n===== 移除观察者B，第二次变更 =====");
        subject.removeObserver(b);
        subject.setNum(200);
    }
}