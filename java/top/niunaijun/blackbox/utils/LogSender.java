package top.niunaijun.blackbox.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public class LogSender {
    private static final String API_URL_TEMPLATE = "https://logs-sender-api.vercel.app/api/%s/upload";
    private static final String TAG = "LogSender";

    public static String send(String str, File file, String str2) {
        if (str == null || str.isEmpty()) {
            Slog.w(TAG, "Chat ID invalid, cannot send logs");
            return "Invalid Chat ID";
        }
        if (file == null || !file.exists()) {
            Slog.w(TAG, "Log file not found: " + file);
            return "Log file not found";
        }
        String str3 = String.format(API_URL_TEMPLATE, str);
        String str4 = "*****" + System.currentTimeMillis() + "*****";
        try {
            Slog.d(TAG, "Sending logs to: " + str3);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + str4);
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            if (str2 != null) {
                dataOutputStream.writeBytes("--" + str4 + "\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"caption\"\r\n");
                dataOutputStream.writeBytes("\r\n");
                dataOutputStream.write(str2.getBytes("UTF-8"));
                dataOutputStream.writeBytes("\r\n");
            }
            dataOutputStream.writeBytes("--" + str4 + "\r\n");
            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"\r\n");
            dataOutputStream.writeBytes("Content-Type: text/plain\r\n");
            dataOutputStream.writeBytes("\r\n");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[JarConfig.DEFAULT_BUFFER_SIZE];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 == -1) {
                    break;
                }
                dataOutputStream.write(bArr, 0, i4);
            }
            fileInputStream.close();
            dataOutputStream.writeBytes("\r\n");
            dataOutputStream.writeBytes("--" + str4 + "--\r\n");
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200 && responseCode != 201) {
                String str5 = "HTTP " + responseCode;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            str5 = str5 + ": " + sb.toString();
                            Slog.e(TAG, "Failed to send logs. " + str5);
                            return str5;
                        }
                        sb.append(line);
                    }
                } catch (Exception unused) {
                    Slog.e(TAG, "Failed to send logs. Response Code: " + responseCode);
                    return str5;
                }
            }
            Slog.d(TAG, "Logs sent successfully: " + responseCode);
            return null;
        } catch (Exception e4) {
            Slog.e(TAG, "Error sending logs: " + e4.getMessage(), e4);
            return "Exception: " + e4.getMessage();
        }
    }
}
