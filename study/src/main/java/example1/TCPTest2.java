package example1;



import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPTest2 {

    // Client: send a file to the server
    public void client() throws IOException {
        // 1. Create a Socket: specify the server's IP address and port
        InetAddress inetAddress = InetAddress.getByName("10.0.0.121");
        int port = 9090;
        Socket socket = new Socket(inetAddress, port);

        // 2. Create file and file input stream
        File file = new File("pic.jpg");
        FileInputStream fis = new FileInputStream(file);

        // 3. Get output stream from socket
        OutputStream os = socket.getOutputStream();

        // 4. Read file and send over socket
        byte[] buffer = new byte[1024];
        int len;
        while ((len = fis.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }
        System.out.println("File sent successfully.");

        // 5. Close resources
        os.close();
        fis.close();
        socket.close();
    }

    // Server: receive the file and save locally
    public void server() throws IOException {
        // 1. Create server socket
        int port = 9090;
        ServerSocket serverSocket = new ServerSocket(port);

        // 2. Accept connection from client
        Socket socket = serverSocket.accept();

        // 3. Get input stream from socket
        InputStream is = socket.getInputStream();

        // 4. Create file and file output stream
        File file = new File("pic_copy.jpg");
        FileOutputStream fos = new FileOutputStream(file);

        // 5. Read from socket and write to file
        byte[] buffer = new byte[1024];
        int len;
        while ((len = is.read(buffer)) != -1) {
            fos.write(buffer, 0, len);
        }

        System.out.println("File received and saved.");

        // 6. Close resources
        fos.close();
        is.close();
        socket.close();
        serverSocket.close();
    }

    // Main method to control the order
    public static void main(String[] args) {
        System.out.println("Working directory: " + System.getProperty("user.dir"));
        TCPTest2 test = new TCPTest2();

        // Start server in a new thread
        new Thread(() -> {
            try {
                test.server();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();

        // Wait a moment to ensure server is ready
        try {
            Thread.sleep(1000); // 1 second delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Start client
        try {
            test.client();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
