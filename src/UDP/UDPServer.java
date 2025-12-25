package UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServer {
    public static void main(String[] args) throws IOException {
        byte[] receiveData = new byte[1024];
        byte[] sendData = new byte[1024];

        try (// 绑定端口9876
        DatagramSocket serverSocket = new DatagramSocket(9876)) {
            System.out.println("UDP服务器已启动，监听端口9876...");

            while (true) {
                // 接收客户端数据报
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                serverSocket.receive(receivePacket);
                String clientSentence = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("收到客户端消息：" + clientSentence);

                // 转换为大写
                String capitalizedSentence = clientSentence.toUpperCase();
                sendData = capitalizedSentence.getBytes();

                // 获取客户端地址和端口，返回响应
                InetAddress IPAddress = receivePacket.getAddress();
                int port = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, port);
                serverSocket.send(sendPacket);
                System.out.println("已向客户端返回：" + capitalizedSentence + "\n");
            }
        }
    }
}
