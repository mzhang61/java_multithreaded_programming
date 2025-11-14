package example1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPTest1 {

    public void server() {
        ServerSocket serverSocket = null;
        Socket socket = null;
        InputStream is = null;

        try {
            int port = 8989;
            serverSocket = new ServerSocket(port);
            System.out.println("服务器端已开启，等待客户端连接...");

            socket = serverSocket.accept();
            System.out.println("收到了来自于 " + socket.getInetAddress().getHostAddress() + " 的连接");

            is = socket.getInputStream();
            byte[] buffer = new byte[5];
            int len;
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            while ((len = is.read(buffer)) != -1) {
                baos.write(buffer, 0, len);
            }

            System.out.println("收到的数据：" + baos.toString());
            System.out.println("数据接收完毕");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (socket != null) socket.close();
                if (serverSocket != null) serverSocket.close();
                if (is != null) is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void client() {
        Socket socket = null;
        OutputStream os = null;

        try {
            InetAddress inetAddress = InetAddress.getByName("10.0.0.121"); // 本地回环地址更稳妥
            int port = 8989;
            socket = new Socket(inetAddress, port);

            os = socket.getOutputStream();
            os.write("你好，我是客户端，请多多关照".getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (os != null) os.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // 控制程序执行顺序
    public static void main(String[] args) {
        TCPTest1 t = new TCPTest1();

        // 启动服务端线程
        new Thread(() -> t.server()).start();

        // 等待服务端启动
        try {
            Thread.sleep(1000); // 延迟 1 秒
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 启动客户端
        t.client();
    }
}