import java.net.*;
import java.nio.charset.StandardCharsets;
class Network implements AutoCloseable {
    static final int PORT=5050; final boolean host; final DatagramSocket socket;
    volatile SocketAddress peer; volatile int remoteInput; volatile long lastSeen; volatile String snapshot; volatile boolean closed;
    Network(boolean host,String ip) throws Exception {this.host=host;socket=host?new DatagramSocket(PORT):new DatagramSocket();if(!host)peer=new InetSocketAddress(InetAddress.getByName(ip),PORT);Thread t=new Thread(this::receive,"udp-receiver");t.setDaemon(true);t.start();}
    void receive(){byte[] buf=new byte[8192];while(!closed){try{DatagramPacket p=new DatagramPacket(buf,buf.length);socket.receive(p);String s=new String(p.getData(),0,p.getLength(),StandardCharsets.US_ASCII);if(peer!=null&&!peer.equals(p.getSocketAddress()))continue;
        if(host&&s.matches("I [0-9]{1,2}")){int v=Integer.parseInt(s.substring(2));if(v>31)continue;peer=p.getSocketAddress();remoteInput=v;lastSeen=System.currentTimeMillis();}
        else if(!host&&s.startsWith("S ")){snapshot=s;lastSeen=System.currentTimeMillis();}
    }catch(Exception e){if(closed)return;}}}
    void send(String s){SocketAddress dest=peer;if(dest==null||closed)return;try{byte[] b=s.getBytes(StandardCharsets.US_ASCII);socket.send(new DatagramPacket(b,b.length,dest));}catch(Exception ignored){}}
    boolean connected(){return System.currentTimeMillis()-lastSeen<2000;}
    public void close(){closed=true;socket.close();}
}
