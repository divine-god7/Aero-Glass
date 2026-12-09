package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u55 {
    public static final w82 a = new w82(200, 299, 1);

    public final String a(String str) {
        URLConnection openConnection = new URL(str).openConnection();
        openConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        try {
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestProperty("User-Agent", "LiquidGlassLauncher (Android)");
            w82 w82Var = a;
            int i = w82Var.o;
            int i2 = w82Var.p;
            int responseCode = httpURLConnection.getResponseCode();
            if (i > responseCode || responseCode > i2) {
                throw new IOException("HTTP " + httpURLConnection.getResponseCode());
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, c60.a), 8192);
            try {
                String d = jm4.d(bufferedReader);
                bufferedReader.close();
                return d;
            } finally {
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }
}
