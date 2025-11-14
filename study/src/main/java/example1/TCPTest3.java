package example1;

import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPTest3 {

    // Client: Send a file to the server and receive confirmation
    public void client() throws IOException {
        // 1. Create a socket (connect to the server)
        InetAddress inetAddress = InetAddress.getByName("10.0.0.121"); // Server IP
        int port = 9090;
        Socket socket = new Socket(inetAddress, port);

        // 2. Prepare file and input stream
        File file = new File("pic.jpg");
        FileInputStream fis = new FileInputStream(file);

        // 3. Get output stream from socket
        OutputStream os = socket.getOutputStream();

        // 4. Send file data
        byte[] buffer = new byte[1024];
        int len;
        while ((len = fis.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }
        System.out.println("File sent.");
        socket.shutdownOutput(); // Indicate that client has finished sending

        // 5. Receive response from server
        InputStream is = socket.getInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer1 = new byte[5];
        int len1;
        while ((len1 = is.read(buffer1)) != -1) {
            baos.write(buffer1, 0, len1);
        }
        System.out.println("Response from server: " + baos.toString());

        // 6. Close resources
        baos.close();
        is.close();
        os.close();
        fis.close();
        socket.close();
    }

    // Server: Receive file from client and send back confirmation
    public void server() throws IOException {
        int port = 9090;
        ServerSocket serverSocket = new ServerSocket(port);
        Socket socket = serverSocket.accept(); // Blocking wait for client
        System.out.println("Client connected: " + socket.getInetAddress().getHostAddress());

        InputStream is = socket.getInputStream();
        FileOutputStream fos = new FileOutputStream(new File("pic_copy2.jpg"));

        byte[] buffer = new byte[1024];
        int len;
        while ((len = is.read(buffer)) != -1) {
            fos.write(buffer, 0, len);
        }
        System.out.println("File received and saved.");

        // Send confirmation message back to client
        OutputStream os = socket.getOutputStream();
        os.write("Your picture is beautiful. I received it.".getBytes());

        // Close all resources
        os.close();
        fos.close();
        is.close();
        socket.close();
        serverSocket.close();
    }

    // Main method to run server and client
    public static void main(String[] args) {
        TCPTest3 test = new TCPTest3();

        // Start server in a new thread
        new Thread(() -> {
            try {
                test.server();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();

        // Wait a little to ensure the server is ready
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