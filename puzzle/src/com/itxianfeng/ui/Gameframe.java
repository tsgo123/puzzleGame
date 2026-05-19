package com.itxianfeng.ui;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.util.Random;

public class Gameframe extends JFrame implements KeyListener, ActionListener {
    int[][] data=new int[4][4];
    int[][] win=new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,0}};
    int x=0;
    int y=0;
    int step=0;
    String path="E:\\javaTest\\puzzlegame\\image\\girl\\girl1\\";
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reloginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("退出游戏");
    JMenuItem accountItem = new JMenuItem("公众号");
    JMenuItem girlItem = new JMenuItem("女孩");
    JMenuItem sportItem = new JMenuItem("运动");
    JMenuItem animalItem = new JMenuItem("动物");
    JMenuItem read0Item = new JMenuItem("读档0(空)");
    JMenuItem read1Item = new JMenuItem("读档1(空)");
    JMenuItem read2Item = new JMenuItem("读档2(空)");
    JMenuItem save0Item = new JMenuItem("存档0(空)");
    JMenuItem save1Item = new JMenuItem("存档1(空)");
    JMenuItem save2Item = new JMenuItem("存档2(空)");
    JMenu readMenu = new JMenu("读档");
    JMenu saveMenu = new JMenu("存档");
    public Gameframe() throws IOException, ClassNotFoundException {
        initJFram();
        initJMenuBar();
        initsave();
        initData();
        initImage();
        this.setVisible(true);
    }

    private void initsave() throws IOException, ClassNotFoundException {
        File file=new File("E:\\javaTest\\puzzlegame\\save");
        File[] files = file.listFiles();
        for (File file1 : files) {
            ObjectInputStream ois=new ObjectInputStream(new FileInputStream(file1));
            copy o=(copy) ois.readObject();
            if(o!=null){
                read0Item.setText("读档0("+o.getStep()+"步)");
                read1Item.setText("读档1("+o.getStep()+"步)");
                read2Item.setText("读档2("+o.getStep()+"步)");
                save0Item.setText("存档0("+o.getStep()+"步)");
                save1Item.setText("存档1("+o.getStep()+"步)");
                save2Item.setText("存档2("+o.getStep()+"步)");
            }
            ois.close();
        }
    }

    private void initData() {
        int []tempArr=new int[]{0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Random rand=new Random();
        for(int i=0;i<tempArr.length;i++){
            int randomIndex=rand.nextInt(tempArr.length);
            int temp=tempArr[i];
            tempArr[i]=tempArr[randomIndex];
            tempArr[randomIndex]=temp;
        }
        for(int i=0;i<tempArr.length;i++){
            if(tempArr[i]==0){
                x=i/4;
                y=i%4;
            }
             data[i/4][i%4]=tempArr[i];
        }
    }

    private void initImage() {
        this.getContentPane().removeAll();
        if(isWin()){
            JLabel jLabel=new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\win.png"));
            jLabel.setBounds(203,283,197,73);
            this.getContentPane().add(jLabel);
        }
        JLabel jLabel1=new JLabel("步数："+step);
        jLabel1.setBounds(50,30,100,20);
        this.getContentPane().add(jLabel1);
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++) {
                ImageIcon icon = new ImageIcon(path + data[i][j] + ".jpg");
                JLabel jLabel = new JLabel(icon);
                jLabel.setBounds(j * 105+83, i * 105+134, 105, 105);
                jLabel.setBorder(new BevelBorder(1));
                this.getContentPane().add(jLabel);
            }
        }
        JLabel jLabel=new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\background.png"));
        jLabel.setBounds(040,40,508,560);
        this.getContentPane().add(jLabel);
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu functionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于我们");
        JMenu changeMenu = new JMenu("切换图片");

        changeMenu.add(girlItem);
        changeMenu.add(sportItem);
        changeMenu.add(animalItem);

        readMenu.add(read0Item);
        readMenu.add(read1Item);
        readMenu.add(read2Item);
        saveMenu.add(save0Item);
        saveMenu.add(save1Item);
        saveMenu.add(save2Item);

        functionMenu.add(changeMenu);
        functionMenu.add(replayItem);
        functionMenu.add(reloginItem);
        functionMenu.add(closeItem);
        functionMenu.add(readMenu);
        functionMenu.add(saveMenu);
        aboutMenu.add(accountItem);

        replayItem.addActionListener(this);
        reloginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);

        girlItem.addActionListener(this);
        sportItem.addActionListener(this);
        animalItem.addActionListener(this);

        read0Item.addActionListener(this);
        read1Item.addActionListener(this);
        read2Item.addActionListener(this);
        save0Item.addActionListener(this);
        save1Item.addActionListener(this);
        save2Item.addActionListener(this);

        menuBar.add(functionMenu);
        menuBar.add(aboutMenu);
        this.setJMenuBar(menuBar);
    }

    private void initJFram() {
        this.setSize(603, 680);
        this.setTitle("拼图小游戏1.0");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(3);
        this.setLayout(null);
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode=e.getKeyCode();
        if(keyCode==65){
            this.getContentPane().removeAll();
            JLabel jLabel=new JLabel(new ImageIcon(path+"\\all.jpg"));
            jLabel.setBounds(83,134,420,420);
            this.getContentPane().add(jLabel);
            JLabel jLabel1=new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\background.png"));
            jLabel1.setBounds(040,40,508,560);
            this.getContentPane().add(jLabel1);
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(isWin())
            return;
        //判断用户是否按下了方向键,左：37,上：38,右：39,下：40
        int keyCode=e.getKeyCode();
        if(keyCode==40){
            if(x==3)
                return;
            data[x][y]=data[x+1][y];
            data[x+1][y]=0;
            x++;
            step++;
            initImage();
        }
        else if(keyCode==38){
            if(x==0)
                return;
            data[x][y]=data[x-1][y];
            data[x-1][y]=0;
            x--;
            step++;
            initImage();
        }
        else if(keyCode==39){
            if(y==3)
                return;
            data[x][y]=data[x][y+1];
            data[x][y+1]=0;
            y++;
            step++;
            initImage();
        }
        else if(keyCode==37){
            if(y==0)
                return;
            data[x][y]=data[x][y-1];
            data[x][y-1]=0;
            y--;
            step++;
            initImage();
        }
        else if(keyCode==65){
            initImage();
        }
        else if(keyCode==87){
            data=new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,0}};
            initImage();
        }
    }
    public boolean isWin(){
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(data[i][j]!=win[i][j])
                    return false;
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source=e.getSource();
        if(source==replayItem){
            initData();
            step=0;
            initImage();
        }
        else if(source==reloginItem){
            this.setVisible(false);
            try {
                new Loginframe();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(source==closeItem){
            System.exit(0);
        }
        else if(source==accountItem){
            JDialog jDialog=new JDialog();
            JLabel jLabel=new JLabel(new ImageIcon("E:\\javaTest\\puzzlegame\\image\\about.png"));
            jLabel.setBounds(0,0,258,258);
            jDialog.getContentPane().add(jLabel);
            jDialog.setSize(344,344);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
        else if(source==girlItem){
            Random random=new Random();
            int num=random.nextInt(13)+1;
            path="E:\\javaTest\\puzzlegame\\image\\girl\\girl"+num+"\\";
            initData();
            step=0;
            initImage();
        }
        else if(source==sportItem){
            Random random=new Random();
            int num=random.nextInt(8)+1;
            path="E:\\javaTest\\puzzlegame\\image\\sport\\sport"+num+"\\";
            initData();
            step=0;
            initImage();
        }
        else if(source==animalItem){
            Random random=new Random();
            int num=random.nextInt(10)+1;
            path="E:\\javaTest\\puzzlegame\\image\\animal\\animal"+num+"\\";
            initData();
            step=0;
            initImage();
        }
        else if(source==save0Item||source==save1Item||source==save2Item){
            JMenuItem jMenuItem=(JMenuItem) source;
            String text=jMenuItem.getText();
            int index=text.charAt(2)-'0';
            try {
                ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("E:\\javaTest\\puzzlegame\\save\\"+"save"+index+".data"));
                oos.writeObject(new copy(data,x,y,step,path));
                oos.close();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            jMenuItem.setText("存档"+index+"("+step+")");
            readMenu.getItem(index).setText("读档"+index+"("+step+")");
        }
        else if(source==read0Item||source==read1Item||source==read2Item){
            JMenuItem jMenuItem=(JMenuItem) source;
            String text=jMenuItem.getText();
            int index=text.charAt(2)-'0';
            try {
                ObjectInputStream ois=new ObjectInputStream(new FileInputStream("E:\\javaTest\\puzzlegame\\save\\"+"save"+index+".data"));
                copy copy=(copy) ois.readObject();
                data=copy.getData();
                x=copy.getX();
                y=copy.getY();
                step=copy.getStep();
                path=copy.getPath();
                initImage();
                ois.close();
            } catch (IOException | ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
