package FileUpload;

import java.io.*;
import java.net.*;

/**
 * TCP文件服务器
 * 功能：监听客户端连接，接收文件请求，返回文件内容或错误信息
 */
class TCPFileServer {
    /**
     * 主方法
     * @param argv 命令行参数
     * @throws Exception 异常处理
     */
    public static void main(String[] argv) throws Exception {
        String clientSentence;
        
        // 创建服务器Socket，监听端口6789
        ServerSocket welcomeSocket = new ServerSocket(6789);
        System.out.println("TCP文件服务器已启动，监听端口6789...");

        while (true) {
            // 等待客户端连接
            System.out.println("等待客户端连接...");
            Socket connectionSocket = welcomeSocket.accept();
            System.out.println("客户端已连接：" + connectionSocket.getInetAddress().getHostAddress());
            // 输入流：读取客户端发送的文件名
            BufferedReader infromClient = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));
            // 输出流：向客户端发送文件内容或错误信息
            DataOutputStream outToClient = new DataOutputStream(connectionSocket.getOutputStream());
            // 读取客户端请求的文件名
            clientSentence = infromClient.readLine();
            System.out.println("收到客户端请求，文件名：" + clientSentence);
            try {
                // 读取文件内容
                RandomAccessFile in = new RandomAccessFile(clientSentence, "r");
                String s;
                String total = "";
                while ((s = in.readLine()) != null) {
                    total = total + s; // 拼接文件内容（无换行符，存在缺陷）
                }
                // 发送文件内容到客户端
                outToClient.writeBytes(total + '\n');
                System.out.println("文件" + clientSentence + "发送成功");
                in.close();
            } catch (Exception e) {
                // 文件不存在时返回错误信息
                outToClient.writeBytes(clientSentence + " not found \n");
                System.out.println("文件" + clientSentence + "不存在，已返回错误信息");
            }
            // 关闭连接
            connectionSocket.close();
            System.out.println("客户端连接已关闭");
        }
    }
}