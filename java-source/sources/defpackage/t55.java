package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t55 {
    public static final w82 a = new w82(200, 299, 1);

    public static byte[] a(String str, long j) {
        if (!str.startsWith("https://")) {
            throw new IOException("not HTTPS");
        }
        URLConnection openConnection = new URL(str).openConnection();
        openConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        try {
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 404 || responseCode == 410) {
                throw new rb3("nothing published there");
            }
            w82 w82Var = a;
            int i = w82Var.o;
            if (responseCode > w82Var.p || i > responseCode) {
                throw new IOException("HTTP " + responseCode);
            }
            if (httpURLConnection.getContentLengthLong() > j) {
                throw new w05();
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                long j2 = 0;
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        inputStream.close();
                        byteArray.getClass();
                        return byteArray;
                    }
                    j2 += read;
                    if (j2 > j) {
                        throw new w05();
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }
}
