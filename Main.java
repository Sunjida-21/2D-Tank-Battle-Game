import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("2D Tank Battle Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel menu = new JPanel(new GridBagLayout());
            menu.setBackground(new Color(22,38,31));
            JPanel buttons = new JPanel(new GridLayout(0,1,0,12));
            buttons.setOpaque(false);
            JLabel title = new JLabel("2D TANK BATTLE", SwingConstants.CENTER);
            title.setForeground(Color.WHITE); title.setFont(new Font("SansSerif",Font.BOLD,36));
            buttons.add(title);
            boolean[] sound = {true};
            JButton start = new JButton("START - Local 2 Player");
            JButton host = new JButton("HOST - UDP");
            JButton join = new JButton("JOIN - UDP");
            JButton settings = new JButton("SETTING");
            JButton audio = new JButton("Sound: ON");
            JButton exit = new JButton("EXIT");
            Runnable back = () -> {frame.setContentPane(menu); frame.revalidate(); frame.repaint();};
            start.addActionListener(e -> launch(frame,back,sound[0],null));
            host.addActionListener(e -> {try {launch(frame,back,sound[0],new Network(true,"localhost"));} catch(Exception ex){JOptionPane.showMessageDialog(frame,ex.getMessage());}});
            join.addActionListener(e -> {String ip=JOptionPane.showInputDialog(frame,"Host IP address","127.0.0.1"); if(ip!=null&&!ip.isBlank()) try {launch(frame,back,sound[0],new Network(false,ip.trim()));} catch(Exception ex){JOptionPane.showMessageDialog(frame,ex.getMessage());}});
            settings.addActionListener(e -> JOptionPane.showMessageDialog(frame,"Player 1: WASD + Space\nPlayer 2: Arrows + Enter\nUDP: Both players use WASD + Space\nEsc: Main menu | R: Restart local game"));
            audio.addActionListener(e -> {sound[0]=!sound[0];audio.setText("Sound: "+(sound[0]?"ON":"OFF"));});
            exit.addActionListener(e -> frame.dispose());
            for(JButton b:new JButton[]{start,host,join,settings,audio,exit}) {b.setFont(new Font("SansSerif",Font.BOLD,17));buttons.add(b);}
            menu.add(buttons); frame.setContentPane(menu); frame.setSize(1000,650);frame.setLocationRelativeTo(null);frame.setVisible(true);
        });
    }
    static void launch(JFrame f,Runnable back,boolean sound,Network network){
        GamePanel game=new GamePanel(sound,network,back); f.setContentPane(game); f.revalidate();game.requestFocusInWindow();
    }
}
