package TCP;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String argv[]) throws Exception {
        String clientSentence;
        String capitalizedSentence;

        try (// 绑定端口6789，启动服务器监听
        ServerSocket welcomeSocket = new ServerSocket(6789)) {
            System.out.println("服务器已启动，监听端口6789...");

            while (true) {
                // 等待客户端连接
                Socket connectionSocket = welcomeSocket.accept();
                System.out.println("客户端已连接：" + connectionSocket.getInetAddress());

                // 读取客户端消息的输入流
                BufferedReader inFromClient = new BufferedReader(
                        new InputStreamReader(connectionSocket.getInputStream())
                );
                // 向客户端发送消息的输出流
                DataOutputStream outToClient = new DataOutputStream(
                        connectionSocket.getOutputStream()
                );

                // 读取客户端发送的字符串
                clientSentence = inFromClient.readLine();
                System.out.println("收到客户端消息：" + clientSentence);

                // 转换为大写并返回
                capitalizedSentence = clientSentence.toUpperCase() + "\n";
                outToClient.writeBytes(capitalizedSentence);
                System.out.println("已向客户端返回：" + capitalizedSentence.trim());

                // 关闭当前连接的流和Socket
                inFromClient.close();
                outToClient.close();
                connectionSocket.close();
                System.out.println("当前客户端连接已关闭\n");
            }
        }
    }
}