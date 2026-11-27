public class SmokeTest {
    public static void main(String[] args) throws Exception {
        GameState g=new GameState();g.tick(2,0);if(g.tanks[0].x!=113)throw new AssertionError("Movement");
        g.tanks[0].x=100;g.tanks[0].y=100;g.tanks[1].x=180;g.tanks[1].y=100;
        for(int i=0;i<160;i++)g.tick(16,0);
        if(g.winner!=0||g.tanks[1].health!=0)throw new AssertionError("Combat");
        if(GameState.parse(g.snapshot()).winner!=0||GameState.parse("S bad")!=null)throw new AssertionError("Snapshot");
        try(Network h=new Network(true,"localhost");Network c=new Network(false,"127.0.0.1")){
            c.send("I 16");for(int i=0;i<100&&!h.connected();i++)Thread.sleep(10);
            if(!h.connected()||h.remoteInput!=16)throw new AssertionError("UDP input");
            h.send(g.snapshot());for(int i=0;i<100&&c.snapshot==null;i++)Thread.sleep(10);
            if(c.snapshot==null||GameState.parse(c.snapshot).winner!=0)throw new AssertionError("UDP snapshot");
        }
        System.out.println("PASS: movement, combat, snapshot validation, UDP loopback");
    }
}
