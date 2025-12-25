package FileUpload;

import java.io.*;
import java.net.*;

/**
 * TCP文件客户端
 * 功能：向服务器发送文件请求，接收服务器返回的文件内容或错误信息
 */
class TCPFileClient {
    /**
     * 主方法
     * @param argv 命令行参数
     * @throws Exception 异常处理
     */
    public static void main(String[] argv) throws Exception {
        String sentence;
        String modifiedSentence;
        // 读取用户输入
        BufferedReader inFromUser = new BufferedReader(new InputStreamReader(System.in));
        // 连接服务器（本地地址，端口6789）
        Socket clientSocket = new Socket("127.0.0.1", 6789);
        // 输出流：向服务器发送文件名
        DataOutputStream outToServer = new DataOutputStream(clientSocket.getOutputStream());
        // 输入流：接收服务器响应（文件内容或错误信息）
        BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        System.out.println("请输入文件名：");
        sentence = inFromUser.readLine();
        // 发送文件名到服务器
        outToServer.writeBytes(sentence + '\n');
        // 接收服务器返回的信息
        modifiedSentence = inFromServer.readLine();
        System.out.println("来自服务器：" + modifiedSentence);
        // 关闭连接
        clientSocket.close();
    }
}
