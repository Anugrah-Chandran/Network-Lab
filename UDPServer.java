import java.net.*;
public class UDPServer{
    public static void main(String args[]) throws Exception{
        DatagramSocket socket = new DatagramSocket(5000);
        System.out.println("Server is starting...");
        byte[] receiveData = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
        socket.receive(receivePacket);
        String sentence = new String(receivePacket.getData(),0,receivePacket.getLength());
        System.out.println("Received:" + sentence);
        sentence = sentence.replace("tbh", "to be honest");
        sentence = sentence.replace("idk", "I don't know");
        sentence = sentence.replace("brb", "be right back");
        sentence = sentence.replace("btw", "by the way");
        sentence = sentence.replace("omg", "oh my god");
        sentence = sentence.replace("fyi", "for your information");
        sentence = sentence.replace("asap", "as soon as possible");
        sentence = sentence.replace("imo", "in my opinion");
        sentence = sentence.replace("lmao", "laughing my ass off");
        sentence = sentence.replace("rofl", "rolling on the floor laughing");
        sentence = sentence.replace("smh", "shaking my head");

        byte[] sendData = sentence.getBytes();
        DatagramPacket sendPacket = new DatagramPacket(sendData,sendData.length,receivePacket.getAddress(),
        receivePacket.getPort());   
        socket.send(sendPacket);
        socket.close();
        

}
}
