package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.ImageDecoder;
import android.util.Base64;
import android.util.Log;
import com.siddastic.launcher.pin.PinWidgetActivity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yc implements z52, pa0, ar0, oe0, c3, fr4 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ yc(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.z52
    public ImageDecoder.Source a() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ImageDecoder.Source createSource = ImageDecoder.createSource((File) obj);
                createSource.getClass();
                return createSource;
            case 11:
                ImageDecoder.Source createSource2 = ImageDecoder.createSource(ByteBuffer.wrap(((h95) obj).a));
                createSource2.getClass();
                return createSource2;
            default:
                ImageDecoder.Source createSource3 = ImageDecoder.createSource(ByteBuffer.wrap(((h95) ((i95) obj)).a));
                createSource3.getClass();
                return createSource3;
        }
    }

    @Override // defpackage.c3
    public void b(Object obj) {
        ud5 ud5Var;
        PinWidgetActivity pinWidgetActivity = (PinWidgetActivity) this.p;
        b3 b3Var = (b3) obj;
        int i = PinWidgetActivity.T;
        b3Var.getClass();
        f44 f44Var = pinWidgetActivity.R;
        if (f44Var == null) {
            x92.g0("adder");
            throw null;
        }
        if (b3Var.o == -1) {
            ud5Var = f44Var.k();
        } else {
            f44Var.cancel();
            ud5Var = rd5.a;
        }
        pinWidgetActivity.o(ud5Var);
    }

    @Override // defpackage.fr4
    public Object c() {
        SQLiteDatabase b;
        byte b2 = this.o;
        Object obj = this.p;
        switch (b2) {
            case 9:
                h54 h54Var = (h54) ((yu) obj).i;
                b = h54Var.b();
                b.beginTransaction();
                try {
                    b.compileStatement("DELETE FROM log_event_dropped").execute();
                    b.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + h54Var.p.j()).execute();
                    b.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                m40 m40Var = (m40) obj;
                b = ((h54) m40Var.q).b();
                b.beginTransaction();
                try {
                    Cursor rawQuery = b.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (rawQuery.moveToNext()) {
                            ki0 a = pv.a();
                            a.A(rawQuery.getString(1));
                            a.r = kv3.b(rawQuery.getInt(2));
                            String string = rawQuery.getString(3);
                            a.p = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(a.a());
                        }
                        rawQuery.close();
                        b.setTransactionSuccessful();
                        b.endTransaction();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((ki0) m40Var.o).z((pv) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                } finally {
                }
        }
    }

    @Override // defpackage.ar0
    public void d(zw3 zw3Var) {
        yi0 yi0Var = (yi0) this.p;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        yi0Var.b.set((yi0) zw3Var.get());
    }

    public n40 e(m40 m40Var) {
        String str;
        o40 o40Var = (o40) this.p;
        URL url = (URL) m40Var.p;
        if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
            Log.i("TRuntime.CctTransportBackend", String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = (String) m40Var.o;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = (String) m40Var.r;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    k44 k44Var = o40Var.a;
                    ss ssVar = (ss) m40Var.q;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    mc2 mc2Var = (mc2) k44Var.o;
                    sc2 sc2Var = new sc2(bufferedWriter, mc2Var.o, mc2Var.p, mc2Var.q, mc2Var.r);
                    sc2Var.h(ssVar);
                    sc2Var.j();
                    sc2Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
                        Log.i("TRuntime.CctTransportBackend", String.format("Status Code: %d", valueOf));
                    }
                    t47.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    t47.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new n40(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, null);
                    }
                    if (responseCode != 200) {
                        return new n40(responseCode, null, 0L, null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long j = bv.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a;
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField != null) {
                                for (String str4 : headerField.split(";")) {
                                    String[] split = str4.trim().split("=", 2);
                                    if (split.length == 2) {
                                        String str5 = split[0];
                                        str = split[1];
                                        if (str5.equals("NID")) {
                                            break;
                                        }
                                    }
                                }
                            }
                            str = null;
                            n40 n40Var = new n40(responseCode, null, j, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return n40Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (c41 | IOException e) {
            t47.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new n40(400, null, 0L, null);
        } catch (ConnectException | UnknownHostException e2) {
            t47.b("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new n40(500, null, 0L, null);
        }
    }

    @Override // defpackage.oe0
    public Object g(t67 t67Var) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case 5:
                return (t67) ((Callable) obj).call();
            case 6:
                ((Runnable) obj).run();
                return dh6.h(null);
            default:
                ((CountDownLatch) obj).countDown();
                return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(41:6|(3:8|(1:10)(1:164)|11)(1:165)|12|(1:14)(1:163)|15|(1:17)|(1:19)(1:162)|20|(3:158|159|(42:161|36|(1:38)|39|(3:41|(2:43|44)(1:46)|45)|47|48|49|50|(1:52)|53|54|(1:56)|57|(1:59)|(1:61)(1:150)|62|(4:65|(2:67|68)(1:70)|69|63)|71|72|(1:74)|75|76|(1:78)(1:149)|79|(1:81)(1:148)|82|(5:135|(1:137)|138|489|143)(1:86)|87|(2:89|(1:91))(2:131|(2:133|134))|92|93|94|95|96|97|98|(1:100)|(3:122|(1:124)|125)(3:108|(1:110)|111)|112|113|(2:115|(2:117|118)(1:119))(1:120)))(3:24|(3:154|155|(1:157))(4:28|(2:31|29)|32|33)|34)|35|36|(0)|39|(0)|47|48|49|50|(0)|53|54|(0)|57|(0)|(0)(0)|62|(1:63)|71|72|(0)|75|76|(0)(0)|79|(0)(0)|82|(1:84)|135|(0)|138|489) */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0694, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0695, code lost:
    
        android.util.Log.e(r3, "Error retrieving app package info.", r0);
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x048a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03e4 A[LOOP:3: B:73:0x03e2->B:74:0x03e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0409  */
    @Override // defpackage.pa0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(defpackage.sh r48) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc.r(sh):java.lang.Object");
    }
}
