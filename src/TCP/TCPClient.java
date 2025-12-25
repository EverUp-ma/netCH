package TCP;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] argv) throws Exception {
        String sentence;
        String modifiedSentence;

        // 读取用户输入的流
        BufferedReader inFromUser = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 连接服务器（本地回环地址+端口6789）
        Socket clientSocket = new Socket("127.0.0.1", 6789);
        System.out.println("已连接到服务器（127.0.0.1:6789），请输入字符串：");

        // 向服务器发送消息的输出流
        DataOutputStream outToServer = new DataOutputStream(
                clientSocket.getOutputStream()
        );
        // 读取服务器返回消息的输入流
        BufferedReader inFromServer = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
        );

        // 读取用户输入
        sentence = inFromUser.readLine();
        // 发送给服务器
        outToServer.writeBytes(sentence + "\n");

        // 读取服务器返回的大写字符串
        modifiedSentence = inFromServer.readLine();
        System.out.println("服务器返回的大写字符串：" + modifiedSentence);

        // 关闭所有流和Socket
        inFromUser.close();
        outToServer.close();
        inFromServer.close();
        clientSocket.close();
    }
}
