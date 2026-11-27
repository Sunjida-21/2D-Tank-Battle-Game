import java.awt.*;
import java.util.*;
class GameState {
    static final int W=960,H=560;
    final Tank[] tanks={new Tank(110,110,1,new Color(58,120,220)),new Tank(850,450,3,new Color(210,88,65))};
    final java.util.List<Projectile> shots=new ArrayList<>();
    final Rectangle[] walls={new Rectangle(0,245,420,70),new Rectangle(540,245,420,70),new Rectangle(230,95,80,65),new Rectangle(650,400,85,65)};
    int winner=-1; boolean hit;
    void tick(int a,int b){if(winner!=-1)return;hit=false;move(0,a);move(1,b);
        for(Iterator<Projectile> it=shots.iterator();it.hasNext();){Projectile p=it.next();p.step();
            if(p.x<0||p.x>W||p.y<0||p.y>H||blockedShot(p)){it.remove();continue;}
            Tank target=tanks[1-p.owner];if(target.bounds().contains(p.x,p.y)){target.health=Math.max(0,target.health-20);hit=true;it.remove();if(target.health==0)winner=p.owner;}
        }
    }
    boolean blockedShot(Projectile p){return walls[2].contains(p.x,p.y)||walls[3].contains(p.x,p.y);}
    void move(int i,int mask){Tank t=tanks[i];if(t.cooldown>0)t.cooldown--;int d=-1;for(int k=0;k<4;k++)if((mask&(1<<k))!=0){d=k;break;}
        if(d>=0){t.direction=d;double ox=t.x,oy=t.y;t.x+=Math.sin(d*Math.PI/2)*3;t.y-=Math.cos(d*Math.PI/2)*3;Rectangle r=t.bounds();boolean blocked=r.x<0||r.y<0||r.x+r.width>W||r.y+r.height>H||r.intersects(tanks[1-i].bounds());for(Rectangle w:walls)blocked|=r.intersects(w);if(blocked){t.x=ox;t.y=oy;}}
        if((mask&16)!=0&&t.cooldown==0){shots.add(new Projectile(t.x+Math.sin(t.direction*Math.PI/2)*24,t.y-Math.cos(t.direction*Math.PI/2)*24,t.direction,i));t.cooldown=25;}
    }
    String snapshot(){StringBuilder s=new StringBuilder("S "+winner);for(Tank t:tanks)s.append(' ').append((int)t.x).append(' ').append((int)t.y).append(' ').append(t.direction).append(' ').append(t.health);s.append(' ').append(shots.size());for(Projectile p:shots)s.append(' ').append((int)p.x).append(' ').append((int)p.y).append(' ').append(p.direction).append(' ').append(p.owner);return s.toString();}
    static GameState parse(String s){try(Scanner sc=new Scanner(s)){if(!sc.next().equals("S"))return null;GameState g=new GameState();g.winner=sc.nextInt();if(g.winner< -1||g.winner>1)return null;for(Tank t:g.tanks){t.x=sc.nextInt();t.y=sc.nextInt();t.direction=sc.nextInt();t.health=sc.nextInt();if(t.x<0||t.x>W||t.y<0||t.y>H||t.direction<0||t.direction>3||t.health<0||t.health>100)return null;}int n=sc.nextInt();if(n<0||n>100)return null;for(int i=0;i<n;i++){int x=sc.nextInt(),y=sc.nextInt(),d=sc.nextInt(),o=sc.nextInt();if(d<0||d>3||o<0||o>1)return null;g.shots.add(new Projectile(x,y,d,o));}return g;}catch(RuntimeException e){return null;}}
}
