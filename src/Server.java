import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class Server {

    private static final int PORT = 5000;

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket =
                new ServerSocket(PORT);

        System.out.println("Server Started...");

        while (true) {

            Socket socket = serverSocket.accept();

            new Thread(() -> {

                try {

                    handleClient(socket);

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }).start();
        }
    }

    private static void handleClient(Socket socket)
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()));

        PrintWriter pw =
                new PrintWriter(
                        socket.getOutputStream(),
                        true);

        String encryptedMsg = br.readLine();

        String request =
                EncryptionUtil.decrypt(encryptedMsg);

        System.out.println("Received: " + request);

        String[] parts = request.split("-");

        if (parts.length != 2) {

            pw.println(
                    EncryptionUtil.encrypt("EMPTY"));

            socket.close();
            return;
        }

        String setName = parts[0];
        String keyName = parts[1];

        Map<String, Map<String, Integer>> data =
                DataStore.getData();

        if (data.containsKey(setName)
                && data.get(setName).containsKey(keyName)) {

            int count =
                    data.get(setName).get(keyName);

            for (int i = 0; i < count; i++) {

                String currentTime =
                        new SimpleDateFormat(
                                "dd-MM-yyyy HH:mm:ss")
                                .format(new Date());

                pw.println(
                        EncryptionUtil.encrypt(currentTime));

                Thread.sleep(1000);
            }

        } else {

            pw.println(
                    EncryptionUtil.encrypt("EMPTY"));
        }

        socket.close();
    }
}