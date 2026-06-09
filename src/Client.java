import java.io.*;
import java.net.Socket;

public class Client {

    public static void main(String[] args)
            throws Exception {

        String host = "localhost";
        int port = 5000;

        Socket socket =
                new Socket(host, port);

        BufferedReader console =
                new BufferedReader(
                        new InputStreamReader(System.in));

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()));

        PrintWriter pw =
                new PrintWriter(
                        socket.getOutputStream(),
                        true);

        System.out.println(
                "Enter Request (Example SetA-Two): ");

        String request = console.readLine();

        String encryptedRequest =
                EncryptionUtil.encrypt(request);

        pw.println(encryptedRequest);

        String response;

        while ((response = br.readLine()) != null) {

            String decrypted =
                    EncryptionUtil.decrypt(response);

            System.out.println(decrypted);
        }

        socket.close();
    }
}