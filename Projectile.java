import java.awt.*;
class Projectile {
    double x,y; final int direction,owner;
    Projectile(double x,double y,int direction,int owner){this.x=x;this.y=y;this.direction=direction;this.owner=owner;}
    void step(){x+=Math.sin(direction*Math.PI/2)*7;y-=Math.cos(direction*Math.PI/2)*7;}
    void draw(Graphics2D g){g.setColor(new Color(255,224,116));g.fillOval((int)x-4,(int)y-4,8,8);}
}
