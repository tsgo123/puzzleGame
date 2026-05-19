package com.itxianfeng.ui;
import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.security.PublicKey;
import java.util.ArrayList;
public class Registerframe extends JFrame implements MouseListener {
    ArrayList<User> users = new ArrayList<>();
    JButton register = new JButton();
    JButton reset = new JButton();
    JTextField username = new JTextField();
    JPasswordField password = new JPasswordField();
    JPasswordField passwordagain=new JPasswordField();
    public Registerframe() throws IOException {
        findtxt();
        initJframe();
        //在这个界面中添加内容
        initView();
        //让当前界面显示出来
        this.setVisible(true);
    }

    private void findtxt() throws IOException {
        BufferedReader br =new BufferedReader(new FileReader("E:\\javaTest\\puzzlegame\\shujuku.txt"));
        String line = null;
        while ((line = br.readLine()) != null) {
            String[] split = line.split("&");
            User user = new User(split[0], split[1]);
            users.add(user);
        }
        br.close();
    }
    private void initView() {
        JLabel usernameText = new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\注册用户名.png"));
        usernameText.setBounds(96, 135, 79, 17);
        this.getContentPane().add(usernameText);

        //2.添加用户名输入框

        username.setBounds(195, 134, 200, 30);
        this.getContentPane().add(username);

        //3.添加密码文字
        JLabel passwordText = new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\注册密码.png"));
        passwordText.setBounds(110, 195, 64, 16);
        this.getContentPane().add(passwordText);

        //4.密码输入框
        password.setBounds(195, 195, 200, 30);
        this.getContentPane().add(password);


        //再次输入密码文字
        JLabel againText = new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\再次输入密码.png"));
        againText.setBounds(93, 256, 96, 30);
        this.getContentPane().add(againText);

        //再次输入密码输入框
        passwordagain.setBounds(195, 256, 200, 30);
        this.getContentPane().add(passwordagain);

        //5.添加注册按钮
        register.setBounds(123, 310, 128, 47);
        register.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\注册按钮.png"));
        //去除按钮的边框
        register.setBorderPainted(false);
        //去除按钮的背景
        register.setContentAreaFilled(false);
        //给注册按钮绑定鼠标事件
        register.addMouseListener(this);
        this.getContentPane().add(register);

        //6.添加重置按钮
        reset.setBounds(256, 310, 128, 47);
        reset.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\重置按钮.png"));
        //去除按钮的边框
        reset.setBorderPainted(false);
        //去除按钮的背景
        reset.setContentAreaFilled(false);
        //给重置按钮绑定鼠标事件
        reset.addMouseListener(this);
        this.getContentPane().add(reset);


        //7.添加背景图片
        JLabel background = new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\login\\background.png"));
        background.setBounds(0, 0, 470, 390);
        this.getContentPane().add(background);

    }


    private void initJframe() {
        this.setSize(488, 430);//设置宽高
        this.setTitle("拼图游戏 V1.0注册");//设置标题
        this.setDefaultCloseOperation(3);//设置关闭模式
        this.setLocationRelativeTo(null);//居中
        this.setAlwaysOnTop(true);//置顶
        this.setLayout(null);//取消内部默认布局
    }

    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == register) {
            System.out.println("点击了注册按钮");
            //获取两个文本输入框中的内容
            String usernameInput = username.getText();
            String passwordInput = password.getText();
            String passwordagainInput = passwordagain.getText();

             if (usernameInput.length() == 0 || passwordInput.length() == 0) {
                //校验用户名和密码是否为空
                System.out.println("用户名或者密码为空");
                //调用showJDialog方法并展示弹框
                showJDialog("用户名或者密码为空");

            } else if(contains(new User(usernameInput, passwordInput))){
                System.out.println("用户名已存在");
                showJDialog("用户名已存在");
            }else if (!passwordagainInput.equals(passwordInput)) {
                System.out.println("两次输入的密码不一致");
                showJDialog("两次输入的密码不一致");
            } else{
                 try {
                     BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\javaTest\\puzzlegame\\shujuku.txt",true));
                     bw.write("name="+usernameInput+"&"+"password="+passwordInput);
                     bw.newLine();
                     bw.close();
                 } catch (IOException ex) {
                     throw new RuntimeException(ex);
                 }
                 System.out.println("注册成功");
                //调用showJDialog方法并展示弹框
                showJDialog("注册成功");
                //关闭当前登录界面
                this.setVisible(false);
                //打开游戏的主界面
                //需要把当前登录的用户名传递给游戏界面
                 try {
                     new Loginframe();
                 } catch (IOException ex) {
                     throw new RuntimeException(ex);
                 }
             }
        } else if (e.getSource() == reset) {
            System.out.println("点击了重置按钮");
            //清空文本输入框中的内容
            username.setText("");
            password.setText("");
            passwordagain.setText("");
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getSource() == reset) {
            reset.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\重置按下.png"));
        } else if (e.getSource() == register) {
            register.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\注册按下.png"));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getSource() == reset) {
            reset.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\register\\重置按钮.png"));
        } else if (e.getSource() == register) {
            register.setIcon(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\login\\注册按钮.png"));
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private boolean contains(User userInput) {
        for (int i = 0; i < users.size(); i++) {
            User rightUser = users.get(i);
            if(userInput.getUsername().equals(rightUser.getUsername())){
                //有相同的代表存在，返回true，后面的不需要再比了
                return true;
            }
        }
        //循环结束之后还没有找到就表示不存在
        return false;
    }

    private void showJDialog(String content) {
        //创建一个弹框对象
        JDialog jDialog = new JDialog();
        //给弹框设置大小
        jDialog.setSize(200, 150);
        //让弹框置顶
        jDialog.setAlwaysOnTop(true);
        //让弹框居中
        jDialog.setLocationRelativeTo(null);
        //弹框不关闭永远无法操作下面的界面
        jDialog.setModal(true);

        //创建Jlabel对象管理文字并添加到弹框当中
        JLabel warning = new JLabel(content);
        warning.setBounds(0, 0, 200, 150);
        jDialog.getContentPane().add(warning);

        //让弹框展示出来
        jDialog.setVisible(true);
    }
}
