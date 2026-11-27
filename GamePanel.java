import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
class GamePanel extends JPanel {
    GameState state=new GameState();final HashSet<Integer> keys=new HashSet<>();final Timer timer;final Network network;final boolean sound;
    GamePanel(boolean sound,Network network,Runnable back){this.sound=sound;this.network=network;setFocusable(true);setBackground(Color.BLACK);
        timer=new Timer(16,e->update());
        addKeyListener(new KeyAdapter(){public void keyPressed(KeyEvent e){int k=e.getKeyCode();if(k==KeyEvent.VK_ESCAPE){timer.stop();if(network!=null)network.close();back.run();}else if(k==KeyEvent.VK_R&&network==null){state=new GameState();}else keys.add(k);}public void keyReleased(KeyEvent e){keys.remove(e.getKeyCode());}});
        addFocusListener(new FocusAdapter(){public void focusLost(FocusEvent e){keys.clear();}});timer.start();
    }
    int mask(int... codes){int result=0;for(int i=0;i<codes.length;i++)if(keys.contains(codes[i]))result|=1<<i;return result;}
    void update(){int a=mask(87,68,83,65,32);if(network==null){state.tick(a,mask(38,39,40,37,10));}else if(network.host){if(network.connected())state.tick(a,network.remoteInput);network.send(state.snapshot());}else{network.send("I "+a);String s=network.snapshot;if(s!=null){GameState next=GameState.parse(s);if(next!=null)state=next;}}
        if(sound&&state.hit){Toolkit.getDefaultToolkit().beep();state.hit=false;}repaint();}
    protected void paintComponent(Graphics graphics){super.paintComponent(graphics);Graphics2D g=(Graphics2D)graphics.create();g.scale(getWidth()/960.0,getHeight()/600.0);g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(35,51,42));g.fillRect(0,0,960,40);g.setColor(Color.WHITE);g.setFont(new Font("SansSerif",Font.BOLD,15));g.drawString("P1: "+state.tanks[0].health+"%",20,25);g.drawString("P2: "+state.tanks[1].health+"%",820,25);g.drawString(network==null?"LOCAL MATCH | ESC: Menu":network.connected()?"UDP CONNECTED | ESC: Menu":"WAITING FOR PEER | ESC: Menu",355,25);g.translate(0,40);
        g.setColor(new Color(139,174,96));g.fillRect(0,0,960,560);g.setColor(new Color(207,192,151));g.fillRect(420,0,120,560);g.setColor(new Color(55,145,194));g.fillRect(0,245,960,70);g.setColor(new Color(132,89,54));g.fillRect(420,245,120,70);g.setColor(new Color(100,65,40));for(int y=250;y<315;y+=10)g.drawLine(420,y,540,y);
        for(int i=2;i<4;i++){Rectangle r=state.walls[i];g.setColor(new Color(105,99,86));g.fillRoundRect(r.x,r.y,r.width,r.height,25,25);}
        for(Tank t:state.tanks)t.draw(g);for(Projectile p:state.shots)p.draw(g);
        for(int[] pos:new int[][]{{125,420},{345,190},{790,120},{850,370},{590,90}}){g.setColor(new Color(42,83,39,190));g.fillOval(pos[0]-37,pos[1]-37,74,74);g.setColor(new Color(77,117,48,200));g.fillOval(pos[0]-25,pos[1]-25,50,50);}
        if(state.winner!=-1){g.setColor(new Color(0,0,0,190));g.fillRoundRect(280,200,400,130,20,20);g.setColor(Color.WHITE);g.setFont(new Font("SansSerif",Font.BOLD,32));g.drawString("Player "+(state.winner+1)+" wins!",350,255);g.setFont(new Font("SansSerif",Font.PLAIN,17));g.drawString(network==null?"R: Rematch   ESC: Menu":"ESC: Return to menu",365,290);}g.dispose();}
}
