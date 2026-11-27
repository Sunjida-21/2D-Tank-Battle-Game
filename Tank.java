import java.awt.*;
class Tank {
    double x,y; int direction,health=100,cooldown; final Color color;
    Tank(double x,double y,int direction,Color color){this.x=x;this.y=y;this.direction=direction;this.color=color;}
    Rectangle bounds(){return new Rectangle((int)x-16,(int)y-16,32,32);}
    void draw(Graphics2D g){
        Graphics2D t=(Graphics2D)g.create();t.translate(x,y);t.rotate(direction*Math.PI/2);
        t.setColor(new Color(35,40,40));t.fillRoundRect(-19,-20,10,40,5,5);t.fillRoundRect(9,-20,10,40,5,5);
        t.setColor(color);t.fillRoundRect(-13,-18,26,36,8,8);t.setColor(color.darker());t.fillOval(-10,-10,20,20);t.fillRect(-4,-33,8,25);t.dispose();
        g.setColor(Color.BLACK);g.fillRect((int)x-22,(int)y-33,44,6);g.setColor(new Color(96,240,95));g.fillRect((int)x-22,(int)y-33,44*health/100,6);
    }
}
